package io.ktor.util.pipeline;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ArrayList f86285e = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.camera.camera2.internal.compat.workaround.b f86286a;
    public final in.swiggy.android.utils.toolargetool.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f86287c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f86288d;

    public b(androidx.camera.camera2.internal.compat.workaround.b bVar, in.swiggy.android.utils.toolargetool.d dVar) {
        bVar.getClass();
        ArrayList arrayList = f86285e;
        arrayList.getClass();
        List listJ = u.j(arrayList);
        listJ.getClass();
        this.f86286a = bVar;
        this.b = dVar;
        this.f86287c = listJ;
        this.f86288d = true;
        if (arrayList.isEmpty()) {
            return;
        }
        defpackage.e.f("The shared empty array list has been modified");
        throw null;
    }

    public final String toString() {
        return "Phase `" + this.f86286a.b + "`, " + this.f86287c.size() + " handlers";
    }
}
