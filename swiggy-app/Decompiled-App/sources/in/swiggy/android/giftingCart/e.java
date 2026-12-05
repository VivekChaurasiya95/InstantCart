package in.swiggy.android.giftingCart;

import android.content.Context;
import android.content.SharedPreferences;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.fragments.j;
import in.swiggy.android.giftingCartKit.models.GiftingItemType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;
import kotlinx.serialization.json.r;
import kotlinx.serialization.json.s;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final coil.f f51653a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f51654c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SharedPreferences f51655d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public u1 f51656e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final r f51657f;

    public e(Context context) {
        context.getClass();
        coil.f fVar = new coil.f(a0.f87708a, 17);
        this.f51653a = fVar;
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        n.w(n.a(kotlinx.coroutines.scheduling.d.f88225a.plus(fVar)), null, null, new GiftingCartStateImpl$1(this, null), 3);
        this.b = new ArrayList();
        this.f51655d = context.getSharedPreferences("gifting_cart_pref", 0);
        this.f51657f = s.a(new j(8));
    }

    public static /* synthetic */ void b(e eVar, String str, GiftingItemType giftingItemType, String str2, int i2, int i3) {
        if ((i3 & 8) != 0) {
            i2 = 1;
        }
        eVar.a(i2, giftingItemType, str, str2, null);
    }

    public final void a(int i2, GiftingItemType giftingItemType, String str, String str2, String str3) {
        for (int i3 = 0; i3 < i2; i3++) {
            if (giftingItemType != null && str != null && com.google.android.play.core.appupdate.b.v0(str)) {
                this.b.add(new in.swiggy.android.giftingCartKit.models.d(str, giftingItemType, str2, str3));
            }
        }
        if (str3 != null) {
            this.f51654c = str3;
        }
        e(str3, false);
    }

    public final String c() {
        Object next;
        Iterator it = this.b.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((in.swiggy.android.giftingCartKit.models.d) next).f51677c == null);
        in.swiggy.android.giftingCartKit.models.d dVar = (in.swiggy.android.giftingCartKit.models.d) next;
        if (dVar != null) {
            return dVar.f51677c;
        }
        return null;
    }

    public final GiftingItemType d() {
        in.swiggy.android.giftingCartKit.models.d dVar = (in.swiggy.android.giftingCartKit.models.d) CollectionsKt.d0(this.b);
        if (dVar != null) {
            return dVar.b;
        }
        return null;
    }

    public final void e(String str, boolean z) {
        p.c(this.f51656e);
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        this.f51656e = n.w(n.a(kotlinx.coroutines.scheduling.d.f88225a.plus(this.f51653a)), null, null, new GiftingCartStateImpl$persistState$1(this, z, str, null), 3);
    }

    public final void f() {
        this.b.clear();
        e(null, true);
    }

    public final void g(int i2, String str) {
        int iNextIndex;
        str.getClass();
        ArrayList arrayList = this.b;
        if (i2 == 1) {
            ListIterator listIterator = arrayList.listIterator(arrayList.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    iNextIndex = -1;
                    break;
                } else if (Intrinsics.e(((in.swiggy.android.giftingCartKit.models.d) listIterator.previous()).f51676a, str)) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
            if (iNextIndex != -1) {
                arrayList.remove(iNextIndex);
            }
        } else if (i2 >= 2) {
            Iterator it = arrayList.iterator();
            int i3 = 0;
            while (it.hasNext() && i3 < i2) {
                if (Intrinsics.e(((in.swiggy.android.giftingCartKit.models.d) it.next()).f51676a, str)) {
                    it.remove();
                    i3++;
                }
            }
        }
        e(this.f51654c, arrayList.isEmpty());
    }
}
