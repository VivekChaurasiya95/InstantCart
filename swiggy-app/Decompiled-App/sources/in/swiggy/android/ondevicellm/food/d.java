package in.swiggy.android.ondevicellm.food;

import androidx.work.impl.model.p;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.l;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.ondevicellm.core.c f61128a;

    public d(in.swiggy.android.ondevicellm.core.c cVar) {
        cVar.getClass();
        this.f61128a = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Serializable a(j jVar, List list, int i2, ContinuationImpl continuationImpl) {
        MenuCurationClient$curate$1 menuCurationClient$curate$1;
        String str;
        int i3;
        List list2;
        c cVar;
        String str2;
        if (continuationImpl instanceof MenuCurationClient$curate$1) {
            menuCurationClient$curate$1 = (MenuCurationClient$curate$1) continuationImpl;
            int i4 = menuCurationClient$curate$1.f61111f;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                menuCurationClient$curate$1.f61111f = i4 - Integer.MIN_VALUE;
            } else {
                menuCurationClient$curate$1 = new MenuCurationClient$curate$1(this, continuationImpl);
            }
        } else {
            menuCurationClient$curate$1 = new MenuCurationClient$curate$1(this, continuationImpl);
        }
        Object obj = menuCurationClient$curate$1.f61109d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i5 = menuCurationClient$curate$1.f61111f;
        Throwable th = null;
        try {
            if (i5 == 0) {
                l.b(obj);
                if (list.isEmpty()) {
                    k kVar = Result.b;
                    return EmptyList.f87280a;
                }
                int iD = r.d(i2, 1, 15);
                List listW0 = CollectionsKt.w0(CollectionsKt.s0(new in.swiggy.android.feature.address.a(7), list), 25);
                StringBuilder sb = new StringBuilder("Diner:\n");
                DietaryPreference dietaryPreference = jVar.f61151e;
                List list3 = jVar.f61150d;
                List list4 = jVar.f61149c;
                List list5 = jVar.f61148a;
                List list6 = jVar.b;
                int i6 = e.f61129a[dietaryPreference.ordinal()];
                if (i6 == 1) {
                    str = "vegetarian only, never suggest non-veg";
                } else if (i6 == 2) {
                    str = "prefers non-vegetarian dishes";
                } else {
                    if (i6 != 3) {
                        p.j();
                        return null;
                    }
                    str = "no restriction";
                }
                sb.append("- diet: ".concat(str));
                sb.append('\n');
                if (!list6.isEmpty()) {
                    sb.append("- favourite cuisines: ".concat(CollectionsKt.b0(list6, null, null, null, null, 63)));
                    sb.append('\n');
                }
                if (!list5.isEmpty()) {
                    sb.append("- recently ordered: ".concat(CollectionsKt.b0(list5, null, null, null, null, 63)));
                    sb.append('\n');
                }
                if (!list4.isEmpty()) {
                    sb.append("- liked at this restaurant: ".concat(CollectionsKt.b0(list4, null, null, null, null, 63)));
                    sb.append('\n');
                }
                if (!list3.isEmpty()) {
                    sb.append("- already ordered today: ".concat(CollectionsKt.b0(list3, null, null, null, null, 63)));
                    sb.append('\n');
                }
                String str3 = jVar.f61152f;
                if (str3 != null) {
                    sb.append("- taste: ".concat(str3));
                    sb.append('\n');
                }
                sb.append("- time of day: ".concat(jVar.f61153g));
                sb.append('\n');
                String str4 = jVar.f61154h;
                if (str4 != null) {
                    sb.append("- notes: ".concat(str4));
                    sb.append('\n');
                }
                sb.append("\nMenu (code | dish | category | veg | price | tags):\n");
                int i7 = 0;
                for (Object obj2 : listW0) {
                    int i8 = i7 + 1;
                    if (i7 < 0) {
                        Throwable th2 = th;
                        a0.p();
                        throw th2;
                    }
                    f fVar = (f) obj2;
                    Boolean bool = fVar.f61132d;
                    String str5 = "-";
                    if (Intrinsics.e(bool, Boolean.TRUE)) {
                        str2 = "veg";
                    } else if (Intrinsics.e(bool, Boolean.FALSE)) {
                        str2 = "non-veg";
                    } else {
                        if (bool != null) {
                            Throwable th3 = th;
                            p.j();
                            return th3;
                        }
                        str2 = "-";
                    }
                    Integer num = fVar.f61133e;
                    String strI = num != null ? androidx.camera.camera2.internal.l.i(num.intValue(), "Rs ") : "-";
                    Object obj3 = fVar.f61135g;
                    if (((Collection) obj3).isEmpty()) {
                        obj3 = th;
                    }
                    String strB0 = obj3 != null ? CollectionsKt.b0((Iterable) obj3, ",", null, null, null, 62) : "-";
                    Throwable th4 = th;
                    String str6 = fVar.b;
                    String str7 = fVar.f61131c;
                    if (str7 != null) {
                        str5 = str7;
                    }
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(str6);
                    sb2.append(" | ");
                    sb2.append(str5);
                    sb2.append(" | ");
                    sb2.append(str2);
                    sb.append("C" + i8 + " | " + androidx.camera.camera2.internal.l.w(sb2, " | ", strI, " | ", strB0));
                    sb.append('\n');
                    th = th4;
                    i7 = i8;
                }
                sb.append('\n');
                sb.append("Choose the " + iD + " dishes from this menu that suit the diner best, then list their codes separated by commas, best first. For example: C3,C7,C1");
                sb.append('\n');
                String string = sb.toString();
                k kVar2 = Result.b;
                c cVar2 = c.f61126a;
                in.swiggy.android.ondevicellm.core.c cVar3 = this.f61128a;
                menuCurationClient$curate$1.f61107a = listW0;
                menuCurationClient$curate$1.b = cVar2;
                menuCurationClient$curate$1.f61108c = iD;
                menuCurationClient$curate$1.f61111f = 1;
                Object objB = cVar3.b(string, menuCurationClient$curate$1);
                if (objB == coroutineSingletons) {
                    return coroutineSingletons;
                }
                obj = objB;
                i3 = iD;
                list2 = listW0;
                cVar = cVar2;
            } else {
                if (i5 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i3 = menuCurationClient$curate$1.f61108c;
                cVar = menuCurationClient$curate$1.b;
                list2 = menuCurationClient$curate$1.f61107a;
                l.b(obj);
            }
            cVar.getClass();
            List listA = c.a((String) obj, i3, list2);
            ArrayList arrayList = new ArrayList(b0.q(listA, 10));
            Iterator it = listA.iterator();
            while (it.hasNext()) {
                arrayList.add(new a((f) it.next()));
            }
            k kVar3 = Result.b;
            return arrayList;
        } catch (Throwable th5) {
            k kVar4 = Result.b;
            return new Result.Failure(th5);
        }
    }
}
