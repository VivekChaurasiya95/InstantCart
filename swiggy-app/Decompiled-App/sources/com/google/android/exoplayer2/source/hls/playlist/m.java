package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.offline.StreamKey;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class m extends n {
    public static final m n;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f18555d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f18556e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f18557f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f18558g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f18559h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f18560i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final o0 f18561j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f18562k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Map f18563l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final List f18564m;

    static {
        List list = Collections.EMPTY_LIST;
        n = new m("", list, list, list, list, list, list, null, list, false, Collections.EMPTY_MAP, list);
    }

    public m(String str, List list, List list2, List list3, List list4, List list5, List list6, o0 o0Var, List list7, boolean z, Map map, List list8) {
        super(str, list, z);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list2.size(); i2++) {
            Uri uri = ((l) list2.get(i2)).f18550a;
            if (!arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
        b(arrayList, list3);
        b(arrayList, list4);
        b(arrayList, list5);
        b(arrayList, list6);
        this.f18555d = Collections.unmodifiableList(arrayList);
        this.f18556e = Collections.unmodifiableList(list2);
        this.f18557f = Collections.unmodifiableList(list3);
        this.f18558g = Collections.unmodifiableList(list4);
        this.f18559h = Collections.unmodifiableList(list5);
        this.f18560i = Collections.unmodifiableList(list6);
        this.f18561j = o0Var;
        this.f18562k = list7 != null ? Collections.unmodifiableList(list7) : null;
        this.f18563l = Collections.unmodifiableMap(map);
        this.f18564m = Collections.unmodifiableList(list8);
    }

    public static void b(ArrayList arrayList, List list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            Uri uri = ((k) list.get(i2)).f18548a;
            if (!arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
    }

    public static ArrayList c(int i2, List list, List list2) {
        ArrayList arrayList = new ArrayList(list2.size());
        for (int i3 = 0; i3 < list.size(); i3++) {
            Object obj = list.get(i3);
            for (int i4 = 0; i4 < list2.size(); i4++) {
                StreamKey streamKey = (StreamKey) list2.get(i4);
                if (streamKey.b == i2 && streamKey.f18098c == i3) {
                    arrayList.add(obj);
                    break;
                }
            }
        }
        return arrayList;
    }

    @Override // com.google.android.exoplayer2.offline.a
    public final Object a(List list) {
        ArrayList arrayListC = c(0, this.f18556e, list);
        List list2 = Collections.EMPTY_LIST;
        return new m(this.f18565a, this.b, arrayListC, list2, c(1, this.f18558g, list), c(2, this.f18559h, list), list2, this.f18561j, this.f18562k, this.f18566c, this.f18563l, this.f18564m);
    }
}
