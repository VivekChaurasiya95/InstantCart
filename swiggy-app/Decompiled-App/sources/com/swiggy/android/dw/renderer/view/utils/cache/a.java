package com.swiggy.android.dw.renderer.view.utils.cache;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.e;
import kotlinx.coroutines.sync.c;
import kotlinx.coroutines.sync.d;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f25821a = new a();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f25822c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f25823d = d.a();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, Function2 function2, ContinuationImpl continuationImpl) {
        DynamicWidgetTemplateCacheManager$fetchTemplate$1 dynamicWidgetTemplateCacheManager$fetchTemplate$1;
        if (continuationImpl instanceof DynamicWidgetTemplateCacheManager$fetchTemplate$1) {
            dynamicWidgetTemplateCacheManager$fetchTemplate$1 = (DynamicWidgetTemplateCacheManager$fetchTemplate$1) continuationImpl;
            int i2 = dynamicWidgetTemplateCacheManager$fetchTemplate$1.f25814c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dynamicWidgetTemplateCacheManager$fetchTemplate$1.f25814c = i2 - Integer.MIN_VALUE;
            } else {
                dynamicWidgetTemplateCacheManager$fetchTemplate$1 = new DynamicWidgetTemplateCacheManager$fetchTemplate$1(this, continuationImpl);
            }
        } else {
            dynamicWidgetTemplateCacheManager$fetchTemplate$1 = new DynamicWidgetTemplateCacheManager$fetchTemplate$1(this, continuationImpl);
        }
        Object objD = dynamicWidgetTemplateCacheManager$fetchTemplate$1.f25813a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = dynamicWidgetTemplateCacheManager$fetchTemplate$1.f25814c;
        if (i3 == 0) {
            l.b(objD);
            e eVar = o0.f88175a;
            kotlinx.coroutines.scheduling.d dVar = kotlinx.coroutines.scheduling.d.f88225a;
            DynamicWidgetTemplateCacheManager$fetchTemplate$2 dynamicWidgetTemplateCacheManager$fetchTemplate$2 = new DynamicWidgetTemplateCacheManager$fetchTemplate$2(str, function2, null);
            dynamicWidgetTemplateCacheManager$fetchTemplate$1.f25814c = 1;
            objD = n.D(dVar, dynamicWidgetTemplateCacheManager$fetchTemplate$2, dynamicWidgetTemplateCacheManager$fetchTemplate$1);
            if (objD == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objD);
        }
        return ((Result) objD).f87264a;
    }
}
