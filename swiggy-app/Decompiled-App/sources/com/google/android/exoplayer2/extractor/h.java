package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.extractor.ts.b0;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f17295a = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 14};
    public static final in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a b = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a(6);

    public static void a(int i2, ArrayList arrayList) {
        j jVar;
        Constructor constructor;
        switch (i2) {
            case 0:
                arrayList.add(new com.google.android.exoplayer2.extractor.ts.a());
                return;
            case 1:
                arrayList.add(new com.google.android.exoplayer2.extractor.ts.c());
                return;
            case 2:
                arrayList.add(new com.google.android.exoplayer2.extractor.ts.d(0));
                return;
            case 3:
                arrayList.add(new com.google.android.exoplayer2.extractor.amr.a());
                return;
            case 4:
                in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar = b;
                synchronized (((AtomicBoolean) aVar.f73254a)) {
                    jVar = null;
                    if (((AtomicBoolean) aVar.f73254a).get()) {
                        constructor = (Constructor) aVar.b;
                    } else {
                        try {
                            if (Boolean.TRUE.equals(Class.forName("com.google.android.exoplayer2.ext.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                                aVar.b = Class.forName("com.google.android.exoplayer2.ext.flac.FlacExtractor").asSubclass(j.class).getConstructor(Integer.TYPE);
                            }
                            break;
                        } catch (ClassNotFoundException unused) {
                        } catch (Exception e2) {
                            throw new RuntimeException("Error instantiating FLAC extension", e2);
                        }
                        ((AtomicBoolean) aVar.f73254a).set(true);
                        constructor = (Constructor) aVar.b;
                    }
                }
                if (constructor != null) {
                    try {
                        jVar = (j) constructor.newInstance(0);
                    } catch (Exception e3) {
                        kotlinx.io.a.l("Unexpected error creating FLAC extractor", e3);
                        return;
                    }
                }
                if (jVar != null) {
                    arrayList.add(jVar);
                    return;
                } else {
                    arrayList.add(new com.google.android.exoplayer2.extractor.flac.c());
                    return;
                }
            case 5:
                arrayList.add(new com.google.android.exoplayer2.extractor.flv.b());
                return;
            case 6:
                arrayList.add(new com.google.android.exoplayer2.extractor.mkv.d(0));
                return;
            case 7:
                arrayList.add(new com.google.android.exoplayer2.extractor.mp3.e(0));
                return;
            case 8:
                arrayList.add(new com.google.android.exoplayer2.extractor.mp4.i(0, null, null, Collections.EMPTY_LIST, null));
                arrayList.add(new com.google.android.exoplayer2.extractor.mp4.l(0));
                return;
            case 9:
                arrayList.add(new com.google.android.exoplayer2.extractor.ogg.d());
                return;
            case 10:
                arrayList.add(new com.google.android.exoplayer2.extractor.ts.y());
                return;
            case 11:
                arrayList.add(new b0(1, new com.google.android.exoplayer2.util.w(0L), new androidx.compose.foundation.lazy.grid.w(0, ImmutableList.m())));
                return;
            case 12:
                com.google.android.exoplayer2.extractor.wav.d dVar = new com.google.android.exoplayer2.extractor.wav.d();
                dVar.f17800c = 0;
                dVar.f17801d = -1L;
                dVar.f17803f = -1;
                dVar.f17804g = -1L;
                arrayList.add(dVar);
                return;
            case 13:
            default:
                return;
            case 14:
                arrayList.add(new com.google.android.exoplayer2.extractor.jpeg.a());
                return;
        }
    }
}
