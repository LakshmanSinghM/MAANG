package dsa_revision.graph.hard;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class Pair {

  String s;
  Integer level;

  Pair(String str, int l) {
    s = str;
    level = l;
  }
}

public class WordLedderIBFSGraph {

  public int ladderLength(
    String beginWord,
    String endWord,
    List<String> wordList
  ) {
    Set<String> set = new HashSet<>(wordList); // for better forformance while searching in o(1)
    Queue<Pair> q = new LinkedList<>();
    set.remove(beginWord);
    q.offer(new Pair(beginWord, 1));

    while (!q.isEmpty()) {
      Pair p = q.poll();
      StringBuilder word = new StringBuilder(p.s);

      if (word.toString().equals(endWord)) return p.level;
      //hit
      for (int i = 0; i < word.length(); i++) {
        StringBuilder repWord = new StringBuilder(word);

        for (char c = 'a'; c <= 'z'; c++) {
          repWord.setCharAt(i, c);
          String searchWord = repWord.toString();
          if (set.contains(searchWord)) {
            set.remove(searchWord);
            q.offer(new Pair(searchWord, p.level + 1));
          }
        }
      }
    }
    return 0;
  }

  public static void main(String[] args) {
    System.out.println("Word Ledder has become quite interesting problem now");
  }
}
