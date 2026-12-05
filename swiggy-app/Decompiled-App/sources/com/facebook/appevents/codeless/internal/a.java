package com.facebook.appevents.codeless.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15997a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f15998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f15999d;

    public a(String str, EventBinding$MappingMethod eventBinding$MappingMethod, EventBinding$ActionType eventBinding$ActionType, String str2, ArrayList arrayList, ArrayList arrayList2, String str3, String str4, String str5) {
        str.getClass();
        eventBinding$MappingMethod.getClass();
        eventBinding$ActionType.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        this.f15997a = str;
        this.b = arrayList;
        this.f15998c = arrayList2;
        this.f15999d = str5;
    }

    public final String a() {
        return this.f15999d;
    }

    public final List b() {
        List listUnmodifiableList = Collections.unmodifiableList(this.f15998c);
        listUnmodifiableList.getClass();
        return listUnmodifiableList;
    }

    public final List c() {
        List listUnmodifiableList = Collections.unmodifiableList(this.b);
        listUnmodifiableList.getClass();
        return listUnmodifiableList;
    }
}
