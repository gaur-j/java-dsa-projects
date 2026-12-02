package dsa_project;

import java.util.*;

class FolderNode {
    String name;
    boolean isFile;
    FolderNode parent;
    ArrayList<FolderNode> children = new ArrayList<>();

    FolderNode(String name, boolean isFile) {
        this.name = name;
        this.isFile = isFile;
        this.parent = null;
    }

    void addChild(FolderNode child) {
        children.add(child);
        child.parent = this;
    }
}

class Explorer {
    FolderNode current;
    ArrayDeque<FolderNode> back = new ArrayDeque<>();
    ArrayDeque<FolderNode> forward = new ArrayDeque<>();

    Explorer(FolderNode start) {
        current = start;
    }

    void open(FolderNode f) {
        if (f.isFile == true) {
            System.out.println("Viewer Open");
            return;
        } else {
            back.push(current);
            forward.clear();
            current = f;
            System.out.println(current.name);
        }
    }

    boolean goBack() {
        if (back.isEmpty()) {
            System.out.println("empty");
            return false;
        } else {
            forward.push(current);
            current = back.poll();
            System.out.println(current.name);
            return true;
        }
    }

    boolean goForward() {
        if (forward.isEmpty()) {
            System.out.println("empty");
            return false;
        } else {
            back.push(current);
            current = forward.poll();
            System.out.println(current.name);
            return true;
        }
    }
}

/**
 * mini_file_explorer
 */
public class mini_file_explorer {
    static void printTree(FolderNode node, int val) {
        for (FolderNode child : node.children) {
            System.out.println(" ".repeat(val + 2) + child.name);
            printTree(child, val + 2);
        }
    }

    static void rootTree(FolderNode node) {
        System.out.println(node.name);
    }

    static FolderNode findByName(FolderNode root, String name) {
        if (root == null) {
            return null;
        }

        Queue<FolderNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            FolderNode current = queue.poll();

            if (current.name.equals(name)) {
                return current;
            } else {
                for (FolderNode child : current.children) {
                    queue.add(child);
                }
            }
        }
        return null;
    }

    static String pathof(FolderNode node) {
        if (node == null) {
            return "";
        }

        return pathof(node.parent) + "/" + node.name;
    }

    public static void main(String[] args) {
        // file explorer nodes
        FolderNode root = new FolderNode("root", false);
        FolderNode movies = new FolderNode("movies", false);
        FolderNode docs = new FolderNode("docs", false);
        FolderNode pics = new FolderNode("pics", false);
        FolderNode music = new FolderNode("music", false);
        FolderNode download = new FolderNode("download", false);

        // add folder into root
        root.addChild(movies);
        root.addChild(docs);
        root.addChild(pics);
        root.addChild(music);
        root.addChild(download);

        // sub-folder of file explorer
        FolderNode lastFilm = new FolderNode("lastFilm", false);
        FolderNode favFilm = new FolderNode("favFilm", false);
        FolderNode wordFiles = new FolderNode("wordFiles", false);
        FolderNode PDFFiles = new FolderNode("PDFFiles", false);
        FolderNode favPics = new FolderNode("favPics", false);
        FolderNode lastPlay = new FolderNode("lastPlay", false);
        FolderNode favPlay = new FolderNode("favPlay", false);
        FolderNode Package = new FolderNode("package", false);
        FolderNode games = new FolderNode("games", false);

        // add folder into nodes child list
        movies.addChild(lastFilm);
        movies.addChild(favFilm);

        docs.addChild(wordFiles);
        docs.addChild(PDFFiles);

        pics.addChild(favPics);

        music.addChild(lastPlay);
        music.addChild(favPlay);

        download.addChild(Package);
        download.addChild(games);

        // files of file explorer
        FolderNode lastmovie = new FolderNode("lastmovie.mp4", true);
        FolderNode favmovie = new FolderNode("favmovie.mp4", true);
        FolderNode res = new FolderNode("resume.docs", true);
        FolderNode cvPdf = new FolderNode("cv.pdf", true);
        FolderNode img = new FolderNode("img.png", true);
        FolderNode play = new FolderNode("play.mp3", true);
        FolderNode python = new FolderNode("python", true);
        FolderNode nodejs = new FolderNode("nodejs", true);
        FolderNode GOW = new FolderNode("gow.exe", true);
        FolderNode GTA6 = new FolderNode("gta6.exe", true);

        // adding files of folder
        lastFilm.addChild(lastmovie);
        favFilm.addChild(favmovie);

        wordFiles.addChild(res);
        PDFFiles.addChild(cvPdf);

        favPics.addChild(img);

        lastPlay.addChild(play);

        Package.addChild(python);
        Package.addChild(nodejs);

        games.addChild(GOW);
        games.addChild(GTA6);

        Explorer exp = new Explorer(root);
        exp.open(movies);
        exp.open(docs);
        exp.open(pics);
        exp.open(cvPdf);
        exp.goBack();
        exp.goBack();
        exp.goForward();

        FolderNode searchNode = findByName(root, "gta6.exe");
        System.out.println(pathof(searchNode));

    }
}
