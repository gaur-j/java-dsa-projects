package dsa_project;

import java.util.*;

class FolderNode {
    String name;
    boolean isFile;
    ArrayList<FolderNode> children = new ArrayList<>();
    ArrayList<FolderNode> parents = new ArrayList<>();

    FolderNode(String name, boolean isFile) {
        this.name = name;
        this.isFile = isFile;
    }

    void addChild(FolderNode child) {
        children.add(child);
    }

    void addParent(FolderNode parent) {
        parents.add(parent);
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
            int size = queue.size();

            for (int i = 0; i < size; i++) {

                FolderNode current = queue.poll();

                if (current.name.equals(name)) {
                    return current;
                } else {
                    for (FolderNode child : current.children) {
                        queue.add(child);
                    }
                }
            }
        }
        return null;
    }

    static void parentTree(FolderNode node) {
        if (node == null) {
            return;
        }

        String path = node.name;
        FolderNode curr = node;

        while (!curr.parents.isEmpty()) {
            FolderNode next = curr.parents.get(0);
            path = next.name + "/" + path;
            curr = next;
        }

        System.out.println(path);

    }

    public static void main(String[] args) {
        // file explorer nodes
        FolderNode root = new FolderNode("root", false);
        FolderNode moives = new FolderNode("movies", false);
        FolderNode docs = new FolderNode("docs", false);
        FolderNode pics = new FolderNode("pics", false);
        FolderNode music = new FolderNode("music", false);
        FolderNode download = new FolderNode("download", false);

        // add folder into root
        root.addChild(moives);
        root.addChild(docs);
        root.addChild(pics);
        root.addChild(music);
        root.addChild(download);

        // add folder parent
        moives.addParent(root);
        docs.addParent(root);
        pics.addParent(root);
        download.addParent(root);
        music.addParent(root);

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
        moives.addChild(lastFilm);
        moives.addChild(favFilm);

        lastFilm.addParent(moives);
        favFilm.addParent(moives);

        docs.addChild(wordFiles);
        docs.addChild(PDFFiles);

        wordFiles.addParent(docs);
        PDFFiles.addParent(docs);

        pics.addChild(favPics);
        favPics.addParent(pics);

        music.addChild(lastPlay);
        music.addChild(favPlay);

        lastPlay.addParent(music);
        favPlay.addParent(music);

        download.addChild(Package);
        download.addChild(games);

        Package.addParent(download);
        games.addParent(download);

        // files of file explorer
        FolderNode lastmovie = new FolderNode("lastmoive.mp4", true);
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

        lastmovie.addParent(lastFilm);
        favmovie.addParent(favFilm);

        wordFiles.addChild(res);
        PDFFiles.addChild(cvPdf);

        res.addParent(wordFiles);
        cvPdf.addParent(PDFFiles);

        favPics.addChild(img);
        img.addParent(favPics);

        lastPlay.addChild(play);
        play.addParent(lastPlay);

        Package.addChild(python);
        Package.addChild(nodejs);

        python.addParent(Package);
        nodejs.addParent(Package);

        games.addChild(GOW);
        games.addChild(GTA6);

        GOW.addParent(games);
        GTA6.addParent(games);

        Explorer exp = new Explorer(root);
        exp.open(moives);
        exp.open(docs);
        exp.open(pics);
        exp.open(cvPdf);
        exp.goBack();
        exp.goBack();
        exp.goForward();

        FolderNode searchNode = findByName(root, "gta6.exe");
        parentTree(searchNode);

    }
}
