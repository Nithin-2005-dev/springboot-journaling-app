package net.engineeringdigest.journalApp.controller;

import net.engineeringdigest.journalApp.entity.JournalEntry;
import org.bson.types.ObjectId;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/_journal")
public class JournalEntryController {
    private Map<ObjectId,JournalEntry> journalEntries=new HashMap<>();
    @GetMapping
    public Map<ObjectId,JournalEntry> getAll(){
        return journalEntries;
    }
    @PostMapping
    public void createEntry(@RequestBody JournalEntry myEntry){
        journalEntries.put(myEntry.getId(), myEntry);
    }
    @GetMapping("id/{myId}")
    public JournalEntry getJournalEntryById(@PathVariable ObjectId myId){
        return journalEntries.get(myId);
    }
    @DeleteMapping("id/{myId}")
    public boolean deleteEntryById(@PathVariable ObjectId myId){
        if(journalEntries.containsKey(myId)){
            journalEntries.remove(myId);
            return true;
        }else {
            return false;
        }
    }
    @PutMapping("id/{myId}")
    public JournalEntry updateJournalById(@PathVariable ObjectId myId,@RequestBody JournalEntry myEntry){
        journalEntries.put(myId,myEntry);
        return journalEntries.get(myId);
    }
}