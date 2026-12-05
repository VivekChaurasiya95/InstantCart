package com.google.android.play.core.splitcompat;

import androidx.camera.camera2.internal.l;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f22756a;
    public final String b;

    public b(File file, String str) {
        this.f22756a = file;
        this.b = str;
    }

    public final File a() {
        return this.f22756a;
    }

    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f22756a.equals(bVar.f22756a) && this.b.equals(bVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.f22756a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return l.q("SplitFileInfo{splitFile=", this.f22756a.toString(), ", splitId=", this.b, "}");
    }
}
