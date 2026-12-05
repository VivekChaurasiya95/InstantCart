package com.airbnb.lottie.model.animatable;

import com.airbnb.lottie.animation.keyframe.i;
import com.facebook.o;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.collections.b0;
import kotlinx.serialization.json.l;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements f, o, in.swiggy.android.widget.commons.grid.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f14318a;

    public c(in.swiggy.android.feature.home.bookinghud.b bVar) {
        ArrayList<in.swiggy.android.feature.home.bookinghud.a> arrayList = bVar.f48984a;
        ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
        for (in.swiggy.android.feature.home.bookinghud.a aVar : arrayList) {
            arrayList2.add(new in.swiggy.android.feature.home.bookinghud.c(aVar.f48982a, bVar.b, bVar.f48985c, bVar.f48986d, bVar.f48987e, aVar.b, aVar.f48983c));
        }
        this.f14318a = arrayList2;
    }

    @Override // com.facebook.o
    public void a(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f14318a.add(String.format(Locale.US, "%s=%s", Arrays.copyOf(new Object[]{str, URLEncoder.encode(str2, "UTF-8")}, 2)));
    }

    public void b(l lVar) {
        lVar.getClass();
        this.f14318a.add(lVar);
    }

    @Override // com.airbnb.lottie.model.animatable.f
    public com.airbnb.lottie.animation.keyframe.e c() {
        ArrayList arrayList = this.f14318a;
        return ((com.airbnb.lottie.value.a) arrayList.get(0)).c() ? new i(arrayList, 1) : new com.airbnb.lottie.animation.keyframe.l(arrayList);
    }

    @Override // com.airbnb.lottie.model.animatable.f
    public List e() {
        return this.f14318a;
    }

    public kotlinx.serialization.json.d f() {
        return new kotlinx.serialization.json.d(this.f14318a);
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public int g() {
        return 0;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public int h() {
        return 0;
    }

    @Override // com.airbnb.lottie.model.animatable.f
    public boolean isStatic() {
        ArrayList arrayList = this.f14318a;
        return arrayList.size() == 1 && ((com.airbnb.lottie.value.a) arrayList.get(0)).c();
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public List j() {
        return this.f14318a;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public int o() {
        return 0;
    }

    public /* synthetic */ c(ArrayList arrayList) {
        this.f14318a = arrayList;
    }

    public c() {
        this.f14318a = new ArrayList();
    }
}
