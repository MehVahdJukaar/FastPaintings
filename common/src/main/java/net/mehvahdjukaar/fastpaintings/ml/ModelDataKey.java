package net.mehvahdjukaar.fastpaintings.ml;

public class ModelDataKey<T> {

    public ModelDataKey(Class<T> type){
    }

    @Override
    public int hashCode() {
        return System.identityHashCode(this);
    }
}
