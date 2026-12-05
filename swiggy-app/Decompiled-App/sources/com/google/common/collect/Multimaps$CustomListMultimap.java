package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
class Multimaps$CustomListMultimap<K, V> extends AbstractListMultimap<K, V> {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient com.google.common.base.q f22976f;

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.f22976f = (com.google.common.base.q) objectInputStream.readObject();
        Map map = (Map) objectInputStream.readObject();
        this.f22927d = map;
        this.f22928e = 0;
        for (V v : map.values()) {
            com.google.android.gms.dynamite.f.K(!v.isEmpty());
            this.f22928e = v.size() + this.f22928e;
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.f22976f);
        objectOutputStream.writeObject(this.f22927d);
    }
}
