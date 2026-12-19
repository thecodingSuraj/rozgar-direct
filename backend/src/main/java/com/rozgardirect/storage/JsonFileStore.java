package com.rozgardirect.storage;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import jakarta.annotation.PostConstruct;
import java.nio.file.*;
import java.util.*;
import java.io.IOException;

@Component
public class JsonFileStore {
 private final ObjectMapper mapper; private final Path dir; private final Set<String> names=Set.of("users","workers","jobs","applications","offers","notifications");
 private final Map<String,Object> locks=new HashMap<>();
 public JsonFileStore(ObjectMapper mapper,@Value("${app.data-dir:./data}")String dataDir){this.mapper=mapper;this.dir=Paths.get(dataDir).toAbsolutePath().normalize();names.forEach(n->locks.put(n,new Object()));}
 @PostConstruct public void init()throws IOException{Files.createDirectories(dir);for(String n:names)if(!Files.exists(file(n)))Files.writeString(file(n),"[]");}
 private Path file(String n){if(!names.contains(n))throw new IllegalArgumentException("Unknown JSON collection");return dir.resolve(n+".json");}
 public List<Map<String,Object>> all(String n){synchronized(locks.get(n)){try{return mapper.readValue(file(n).toFile(),new TypeReference<List<Map<String,Object>>>(){});}catch(IOException e){throw new RuntimeException("Cannot read "+n+".json",e);}}}
 public void write(String n,List<Map<String,Object>> rows){synchronized(locks.get(n)){try{Path tmp=dir.resolve(n+".tmp");mapper.writerWithDefaultPrettyPrinter().writeValue(tmp.toFile(),rows);Files.move(tmp,file(n),StandardCopyOption.REPLACE_EXISTING);}catch(IOException e){throw new RuntimeException("Cannot write "+n+".json",e);}}}
 public Map<String,Object> find(String n,String id){return all(n).stream().filter(x->Objects.equals(String.valueOf(x.get("id")),id)).findFirst().orElse(null);}
 public Map<String,Object> by(String n,String key,Object value){return all(n).stream().filter(x->Objects.equals(String.valueOf(x.get(key)),String.valueOf(value))).findFirst().orElse(null);}
 public Map<String,Object> save(String n,Map<String,Object> item){synchronized(locks.get(n)){List<Map<String,Object>> rows=all(n);if(item.get("id")==null)item.put("id",UUID.randomUUID().toString());item.putIfAbsent("createdAt",java.time.Instant.now().toString());int at=-1;for(int i=0;i<rows.size();i++)if(Objects.equals(rows.get(i).get("id"),item.get("id"))){at=i;break;}if(at<0)rows.add(item);else rows.set(at,item);write(n,rows);return item;}}
}
