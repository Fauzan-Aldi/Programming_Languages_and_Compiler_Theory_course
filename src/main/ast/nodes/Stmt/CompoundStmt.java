package main.ast.nodes.Stmt;

import main.visitor.IVisitor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CompoundStmt extends Stmt {
    private final List<BlockItem> blockItems = new ArrayList<>();

    public CompoundStmt() {
    }

    public CompoundStmt(List<BlockItem> items) {
        this.blockItems.addAll(items);
    }

    public void addBlockItem(BlockItem bi) {
        blockItems.add(bi);
    }

    public void insertBlockItem(int index, BlockItem bi) {
        blockItems.add(index, bi);
    }

    public boolean removeBlockItem(BlockItem bi) {
        return blockItems.remove(bi);
    }

    public BlockItem removeBlockItem(int index) {
        return blockItems.remove(index);
    }

    public void clearBlockItems() {
        blockItems.clear();
    }

    public void setBlockItems(List<BlockItem> items) {
        blockItems.clear();
        blockItems.addAll(items);
    }

    public List<BlockItem> getBlockItems() {
        return Collections.unmodifiableList(blockItems);
    }

    public int getStatementCount() {
        return blockItems.size();
    }

    @Override
    public String toString() {
        return (blockItems.size()+"");
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}