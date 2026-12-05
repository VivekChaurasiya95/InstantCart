package androidx.sqlite.db;

import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public interface d extends Closeable {
    androidx.sqlite.db.framework.b I0();

    String getDatabaseName();

    void setWriteAheadLoggingEnabled(boolean z);
}
