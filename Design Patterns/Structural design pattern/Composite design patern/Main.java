/******************************************************************************


Composite structural design patern

objects into tree structure, by having component leaf and composite to manage list of leaf (add, remove)

Example
File tree structure

Component -> Leaf
          -> Composite
          
TreeNode -> FileTreeNode
         -> DirectoryComposite


*******************************************************************************/
import java.util.*;

abstract class TreeNode {
    
    protected String fileName;
    
    protected TreeNode(String fileName) {
        this.fileName = fileName;
    }
    
    public abstract void print(String identation);
    
}
class FileTreeNode extends TreeNode {
    public FileTreeNode(String fileName) {
        super(fileName);
    }
    public void print(String identation) {
        System.out.println(identation + "- " + fileName);
    }
}
class DirectoryComposite extends TreeNode {
    private List<TreeNode> files;
    public DirectoryComposite(String fileName) {
        files = new ArrayList<>();
        super(fileName);
    }
    public void add(TreeNode treeNode) {
        files.add(treeNode);
    }
    public void delete(TreeNode treeNode) {
        files.remove(treeNode);
    }
    public void print(String identation) {
        System.out.println(identation + "+ " + fileName);
        for(TreeNode treeNode : files) {
            treeNode.print(identation + " ");
        }
    }
}
public class Main
{
	public static void main(String[] args) {
		DirectoryComposite root = new DirectoryComposite("User");
		DirectoryComposite manimaran = new DirectoryComposite("Manimaran");
		DirectoryComposite playGround = new DirectoryComposite("PlayGround");
		
		playGround.add(new FileTreeNode("ai.txt"));
		playGround.add(new FileTreeNode("sd.txt"));
		playGround.add(new FileTreeNode("dsa.txt"));
		
		manimaran.add(playGround);
		manimaran.add(new FileTreeNode("index.txt"));
		
		DirectoryComposite tools = new DirectoryComposite("Tools");
		tools.add(new FileTreeNode("email-classifier.txt"));
		tools.add(new FileTreeNode("message-classifier.txt"));
		tools.add(new FileTreeNode("callender-planner.txt"));
		tools.add(new FileTreeNode("meeting-reminder.txt"));
		manimaran.add(tools);
		
		root.add(manimaran);
		
		root.print("");
	}
}
