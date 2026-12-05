package com.airbnb.lottie.compose;

import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Typeface;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f14261a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f14262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f14263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f14264e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f14265f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f14266g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f14267h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f14268i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f14269j;

    public t(List list) {
        list.getClass();
        List list2 = list;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (((u) obj).f14270a instanceof Integer) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            if (((u) obj2).f14270a instanceof PointF) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list2) {
            if (((u) obj3).f14270a instanceof Float) {
                arrayList3.add(obj3);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj4 : list2) {
            if (((u) obj4).f14270a instanceof com.airbnb.lottie.value.c) {
                arrayList4.add(obj4);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj5 : list2) {
            if (((u) obj5).f14270a instanceof ColorFilter) {
                arrayList5.add(obj5);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        for (Object obj6 : list2) {
            if (((u) obj6).f14270a instanceof Object[]) {
                arrayList6.add(obj6);
            }
        }
        ArrayList arrayList7 = new ArrayList();
        for (Object obj7 : list2) {
            if (((u) obj7).f14270a instanceof Typeface) {
                arrayList7.add(obj7);
            }
        }
        ArrayList arrayList8 = new ArrayList();
        for (Object obj8 : list2) {
            if (((u) obj8).f14270a instanceof Bitmap) {
                arrayList8.add(obj8);
            }
        }
        ArrayList arrayList9 = new ArrayList();
        for (Object obj9 : list2) {
            if (((u) obj9).f14270a instanceof CharSequence) {
                arrayList9.add(obj9);
            }
        }
        ArrayList arrayList10 = new ArrayList();
        for (Object obj10 : list2) {
            if (((u) obj10).f14270a instanceof Path) {
                arrayList10.add(obj10);
            }
        }
        this.f14261a = arrayList;
        this.b = arrayList2;
        this.f14262c = arrayList3;
        this.f14263d = arrayList4;
        this.f14264e = arrayList5;
        this.f14265f = arrayList6;
        this.f14266g = arrayList7;
        this.f14267h = arrayList8;
        this.f14268i = arrayList9;
        this.f14269j = arrayList10;
    }
}
