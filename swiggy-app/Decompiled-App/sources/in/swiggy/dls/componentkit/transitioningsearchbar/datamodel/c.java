package in.swiggy.dls.componentkit.transitioningsearchbar.datamodel;

import defpackage.w;
import in.swiggy.android.searchpagecommons.j;
import in.swiggy.android.searchpagecommons.k;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f82214a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f82215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f82216d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f82217e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f82218f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k f82219g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j f82220h;

    public c(ArrayList arrayList, String str, String str2, boolean z, Function1 function1, k kVar, k kVar2, j jVar) {
        str.getClass();
        str2.getClass();
        function1.getClass();
        this.f82214a = arrayList;
        this.b = str;
        this.f82215c = str2;
        this.f82216d = z;
        this.f82217e = function1;
        this.f82218f = kVar;
        this.f82219g = kVar2;
        this.f82220h = jVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            return this.f82214a.equals(cVar.f82214a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f82215c, cVar.f82215c) && this.f82216d == cVar.f82216d && Intrinsics.e(this.f82217e, cVar.f82217e) && this.f82218f == cVar.f82218f && this.f82219g == cVar.f82219g && this.f82220h == cVar.f82220h;
        }
        return false;
    }

    public final int hashCode() {
        return this.f82220h.hashCode() + ((this.f82219g.hashCode() + ((this.f82218f.hashCode() + androidx.activity.a.b(w.c(w.b(w.b(this.f82214a.hashCode() * 31, 31, this.b), 31, this.f82215c), 31, this.f82216d), 31, this.f82217e)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TransitioningSearchBarDataModel(availableBusinessLines=");
        sb.append(this.f82214a);
        sb.append(", blSelectedText=");
        sb.append(this.b);
        sb.append(", blUnselectedText=");
        androidx.compose.ui.unit.a.A(sb, this.f82215c, ", showShimmer=", this.f82216d, ", onBusinessLineChangeListener=");
        sb.append(this.f82217e);
        sb.append(", onSearchBarVisible=");
        sb.append(this.f82218f);
        sb.append(", onBusinessLineClick=");
        sb.append(this.f82219g);
        sb.append(", onCrossClick=");
        sb.append(this.f82220h);
        sb.append(")");
        return sb.toString();
    }
}
