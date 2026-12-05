package androidx.camera.core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f1943a;

    public v(List list) {
        if (list == null || list.isEmpty()) {
            com.google.gson.internal.c.t("Cannot set an empty CaptureStage list.");
            throw null;
        }
        this.f1943a = Collections.unmodifiableList(new ArrayList(list));
    }
}
