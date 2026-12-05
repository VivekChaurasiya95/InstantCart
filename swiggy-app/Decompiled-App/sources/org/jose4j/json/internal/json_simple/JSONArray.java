package org.jose4j.json.internal.json_simple;

import in.swiggy.android.widget.rxcards.viewmodels.rig.h;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes8.dex */
public abstract class JSONArray extends ArrayList implements a, b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f90165a = 0;
    private static final long serialVersionUID = 3957988303675231981L;

    public static void c(Collection collection, StringWriter stringWriter) {
        if (collection == null) {
            stringWriter.write("null");
            return;
        }
        stringWriter.write(91);
        boolean z = true;
        for (Object obj : collection) {
            if (z) {
                z = false;
            } else {
                stringWriter.write(44);
            }
            if (obj == null) {
                stringWriter.write("null");
            } else {
                h.M(obj, stringWriter);
            }
        }
        stringWriter.write(93);
    }
}
