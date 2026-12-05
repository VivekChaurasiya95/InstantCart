package kotlinx.serialization.descriptors;

import defpackage.w;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f88466a;
    public List b = EmptyList.f87280a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f88467c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashSet f88468d = new HashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f88469e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f88470f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f88471g = new ArrayList();

    public a(String str) {
        this.f88466a = str;
    }

    public final void a(String str, SerialDescriptor serialDescriptor, List list) {
        str.getClass();
        serialDescriptor.getClass();
        list.getClass();
        if (!this.f88468d.add(str)) {
            StringBuilder sbV = w.v("Element with name '", str, "' is already registered in ");
            sbV.append(this.f88466a);
            throw new IllegalArgumentException(sbV.toString().toString());
        }
        this.f88467c.add(str);
        this.f88469e.add(serialDescriptor);
        this.f88470f.add(list);
        this.f88471g.add(Boolean.FALSE);
    }
}
