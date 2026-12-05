package in.swiggy.android.widget.deal.and.offer.compose.kit;

import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.bouncycastle.crypto.CipherParameters;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class b {
    public static String c(CipherParameters cipherParameters, String str) {
        return str.concat(cipherParameters.getClass().getName());
    }

    public static void d(int i2, String str, String str2, HashMap map) {
        map.put(str2, new org.bouncycastle.pqc.crypto.xmss.a(i2, str));
    }

    public static void e(TextColor textColor, TextStyleV2 textStyleV2, String str, String str2, StringBuilder sb) {
        sb.append(textColor);
        sb.append(str);
        sb.append(textStyleV2);
        sb.append(str2);
    }

    public static /* synthetic */ void f(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, kotlinx.coroutines.internal.j jVar, kotlinx.coroutines.internal.l lVar, kotlinx.coroutines.internal.l lVar2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(jVar, lVar, lVar2) && atomicReferenceFieldUpdater.get(jVar) == lVar) {
        }
    }

    public static /* synthetic */ boolean g(AtomicReference atomicReference, Object obj, Object obj2) {
        while (!atomicReference.compareAndSet(obj, obj2)) {
            if (atomicReference.get() != obj) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean h(AtomicReference atomicReference, Throwable th) {
        while (!atomicReference.compareAndSet(null, th)) {
            if (atomicReference.get() != null) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean i(AtomicReference atomicReference, org.reactivestreams.c cVar, org.reactivestreams.c cVar2) {
        while (!atomicReference.compareAndSet(cVar, cVar2)) {
            if (atomicReference.get() != cVar) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean j(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, Object obj, kotlinx.coroutines.scheduling.h hVar) {
        while (!atomicReferenceFieldUpdater.compareAndSet(obj, hVar, null)) {
            if (atomicReferenceFieldUpdater.get(obj) != hVar) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean k(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, kotlinx.coroutines.channels.b bVar, kotlinx.coroutines.internal.r rVar, kotlinx.coroutines.internal.r rVar2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(bVar, rVar, rVar2)) {
            if (atomicReferenceFieldUpdater.get(bVar) != rVar) {
                return false;
            }
        }
        return true;
    }
}
