package RMOS;

import java.util.ArrayList;
import java.util.List;

public class SessionCaretaker {
   private List<SessionMemento> mementoList = new ArrayList<SessionMemento>();

   public void add(SessionMemento state){
      mementoList.add(state);
   }

   public SessionMemento get(int index){
      return mementoList.get(index);
   }
}