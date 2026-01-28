package leetcode.tree;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-06-18
 * https://leetcode.cn/problems/design-add-and-search-words-data-structure/description/?envType=study-plan-v2&envId=top-interview-150
 *
 * WordDictionary() 初始化词典对象
 * void addWord(word) 将 word 添加到数据结构中，之后可以对它进行匹配
 * bool search(word) 如果数据结构中存在字符串与 word 匹配，则返回 true ；否则，返回  false 。
 * word 中可能包含一些 '.' , 每个 . 都可以表示任何一个字母。
 *
 *
 * 1 <= word.length <= 25
 * addWord 中的 word 由小写英文字母组成
 * search 中的 word 由 '.' 或小写英文字母组成
 * 最多调用 10^4 次 addWord 和 search
 *
 * Trie 字典树
 * 1、每个node: charMap<char, node>, isEnd 表明该结点是否表示一个word的结束
 */
public class DictTrie_211 {
    class TrieNode {
        TrieNode[] childs;
        boolean isEnd;

        TrieNode() {
            childs = new TrieNode[26];
            isEnd = false;
        }
        TrieNode addEdge(char ch, boolean isEnd) {
            int index = ch - 'a';
            if (childs[index] != null) {
                TrieNode tmp = childs[index];
                //如果之前到这里不是word,而该次add 时是word的结束需要设置isEnd = true
                if (!tmp.isEnd && isEnd)
                    tmp.isEnd = isEnd;
                return tmp;
            } else {
                TrieNode newNode = new TrieNode();
                newNode.isEnd = isEnd;
                childs[index] = newNode;
                return newNode;
            }

        }

        TrieNode searchEdge(char ch) {
            int index = ch - 'a';
            return childs[index];
        }

        TrieNode[] getAllChilds() {
            return childs;
        }

    }

    class WordDictionary {

        TrieNode root;

        public WordDictionary() {
            root = new TrieNode();
        }

        public void addWord(String word) {
            TrieNode curr = root;
            for (int i = 0; i < word.length(); i++) {
                char ch = word.charAt(i);
                boolean isEnd = (i == word.length() - 1) ? true : false;
                curr = curr.addEdge(ch, isEnd);
            }
        }

        //word 中有 '.' 可代替任何字符
        public boolean search1(String word) {
            boolean ans = false;
            TrieNode curr = root;
            for (int i = 0; i < word.length(); i++) {
                char ch = word.charAt(i);
                if (ch != '.') {
                    TrieNode next = curr.searchEdge(ch);
                    if (next != null) {
                        curr = next;
                    } else {
                        return false;
                    }
                } else {

                }
            }
            return ans;
        }

        public boolean search(String word) {
            if (word == null || word.length() == 0)
                return false;
            return dfs(word, 0, root);
        }

        boolean dfs(String word, int index, TrieNode curr) {
            //assert curr != null
            if (index == word.length())
                return curr.isEnd;

            char ch = word.charAt(index);
            if (ch != '.') {
                TrieNode next = curr.searchEdge(ch);
                if (next != null) {
                    return dfs(word, index + 1, next);
                } else {
                    return false;
                }
            } else {
                for (int i = 0; i < 26; i++) {
                    TrieNode next = curr.getAllChilds()[i];
                    if (next != null && dfs(word, index + 1, next));
                        return true;
                }
            }
            return false;
        }
    }

    public static void main(String[] args) {

    }
}
