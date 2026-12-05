package com.caverock.androidsvg;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f15806a;

    static {
        int[] iArr = new int[SVG$Unit.values().length];
        f15806a = iArr;
        try {
            iArr[SVG$Unit.px.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f15806a[SVG$Unit.em.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f15806a[SVG$Unit.ex.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f15806a[SVG$Unit.in.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f15806a[SVG$Unit.cm.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f15806a[SVG$Unit.mm.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f15806a[SVG$Unit.pt.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            f15806a[SVG$Unit.pc.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            f15806a[SVG$Unit.percent.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
    }
}
