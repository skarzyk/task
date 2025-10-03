import java.util.*;

public class FileCabinet implements Cabinet {

    private final List<Folder> folders;

    public FileCabinet(List<Folder> folders) {
        this.folders = folders;
    }

    @Override
    public Optional<Folder> findFolderByName(String name) {
        if (name == null) {
            return Optional.empty();
        } else {
            return getAllFolders().stream()
                    .filter(folder -> folder.getName().equals(name))
                    .findFirst();
        }
    }

    @Override
    public List<Folder> findFoldersBySize(String size) {
        if (size == null) {
            return List.of();
        } else {
            return getAllFolders().stream()
                    .filter(folder -> folder.getSize().equals(size))
                    .toList();
        }
    }

    @Override
    public int count() {
        return getAllFolders().size();
    }

    private void dfsAdd(Folder current, List<Folder> out, Set<Folder> visited) {
        if (current == null)
            return;
        if (!visited.add(current))
            return;
        out.add(current);
        if (current instanceof MultiFolder mf) {
            List<Folder> children = mf.getFolders();
            if (children != null) {
                for (Folder child : children) {
                    dfsAdd(child, out, visited);
                }
            }
        }
    }

    private List<Folder> getAllFolders() {
        List<Folder> out = new ArrayList<>();
        Set<Folder> visited = new HashSet<>();
        for (Folder root : folders) {
            dfsAdd(root, out, visited);
        }
        return out;
    }
}


