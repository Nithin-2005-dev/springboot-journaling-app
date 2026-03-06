package net.engineeringdigest.journalApp.controller;

import net.engineeringdigest.journalApp.entity.JournalEntry;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {
    private Map<Long,JournalEntry> journalEntries=new HashMap<>();
    @GetMapping
    public Map<Long,JournalEntry> getAll(){
        return journalEntries;
    }
    @PostMapping
    public void createEntry(@RequestBody JournalEntry myEntry){
        journalEntries.put(myEntry.getId(), myEntry);
    }
    @GetMapping("id/{myId}")
    public JournalEntry getJournalEntryById(@PathVariable long myId){
        return journalEntries.get(myId);
    }
    @DeleteMapping("id/{myId}")
    public boolean deleteEntryById(@PathVariable long myId){
        if(journalEntries.containsKey(myId)){
            journalEntries.remove(myId);
            return true;
        }else {
            return false;
        }
    }
    @PutMapping("id/{myId}")
    public JournalEntry updateJournalById(@PathVariable long myId,@RequestBody JournalEntry myEntry){
        journalEntries.put(myId,myEntry);
        return journalEntries.get(myId);
    }
}
