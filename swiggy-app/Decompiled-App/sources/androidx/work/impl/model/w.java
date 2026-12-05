package androidx.work.impl.model;

import android.database.Cursor;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class w implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.room.x f12670a;
    public final /* synthetic */ x b;

    public w(x xVar, androidx.room.x xVar2) {
        this.b = xVar;
        this.f12670a = xVar2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Boolean boolValueOf;
        Cursor cursorG = androidx.room.util.a.g(this.b.f12671a, this.f12670a, false);
        try {
            if (cursorG.moveToFirst()) {
                boolValueOf = Boolean.valueOf(cursorG.getInt(0) != 0);
            } else {
                boolValueOf = Boolean.FALSE;
            }
            return boolValueOf;
        } finally {
            cursorG.close();
        }
    }

    public final void finalize() {
        this.f12670a.k();
    }
}
