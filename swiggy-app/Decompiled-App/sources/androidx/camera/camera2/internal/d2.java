package androidx.camera.camera2.internal;

import android.util.Size;
import in.juspay.hypersdk.analytics.LogPusherExp;
import java.io.File;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d2 implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1054a;

    public /* synthetic */ d2(int i2) {
        this.f1054a = i2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) throws ParseException {
        boolean z;
        switch (this.f1054a) {
            case 0:
                Size size = (Size) obj;
                Size size2 = (Size) obj2;
                return Long.signum((((long) size.getWidth()) * ((long) size.getHeight())) - (((long) size2.getWidth()) * ((long) size2.getHeight())));
            case 1:
                return ((androidx.camera.core.impl.c) obj).f1425a.compareTo(((androidx.camera.core.impl.c) obj2).f1425a);
            case 2:
                return Intrinsics.f(((androidx.compose.foundation.lazy.layout.v1) obj2).f4081a, ((androidx.compose.foundation.lazy.layout.v1) obj).f4081a);
            case 3:
                return Intrinsics.f(((androidx.compose.foundation.lazy.layout.u0) obj).getIndex(), ((androidx.compose.foundation.lazy.layout.u0) obj2).getIndex());
            case 4:
                com.facebook.internal.instrument.c cVar = (com.facebook.internal.instrument.c) obj;
                com.facebook.internal.instrument.c cVar2 = (com.facebook.internal.instrument.c) obj2;
                if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.internal.instrument.anrreport.c.class)) {
                    try {
                        cVar2.getClass();
                        cVar.getClass();
                        Long l2 = cVar.f16293g;
                        if (l2 == null) {
                            return -1;
                        }
                        long jLongValue = l2.longValue();
                        Long l3 = cVar2.f16293g;
                        if (l3 != null) {
                            return Intrinsics.g(l3.longValue(), jLongValue);
                        }
                        return 1;
                    } catch (Throwable th) {
                        com.facebook.internal.instrument.crashshield.a.a(th, com.facebook.internal.instrument.anrreport.c.class);
                    }
                }
                return 0;
            case 5:
                com.facebook.internal.instrument.c cVar3 = (com.facebook.internal.instrument.c) obj;
                com.facebook.internal.instrument.c cVar4 = (com.facebook.internal.instrument.c) obj2;
                cVar4.getClass();
                cVar3.getClass();
                Long l4 = cVar3.f16293g;
                if (l4 == null) {
                    return -1;
                }
                long jLongValue2 = l4.longValue();
                Long l5 = cVar4.f16293g;
                if (l5 != null) {
                    return Intrinsics.g(l5.longValue(), jLongValue2);
                }
                return 1;
            case 6:
                com.facebook.internal.instrument.errorreport.a aVar = (com.facebook.internal.instrument.errorreport.a) obj;
                com.facebook.internal.instrument.errorreport.a aVar2 = (com.facebook.internal.instrument.errorreport.a) obj2;
                aVar2.getClass();
                aVar.getClass();
                Long l6 = aVar.f16299c;
                if (l6 == null) {
                    return -1;
                }
                long jLongValue3 = l6.longValue();
                Long l7 = aVar2.f16299c;
                if (l7 != null) {
                    return Intrinsics.g(l7.longValue(), jLongValue3);
                }
                return 1;
            case 7:
                com.google.android.exoplayer2.source.dash.manifest.b bVar = (com.google.android.exoplayer2.source.dash.manifest.b) obj;
                com.google.android.exoplayer2.source.dash.manifest.b bVar2 = (com.google.android.exoplayer2.source.dash.manifest.b) obj2;
                int iCompare = Integer.compare(bVar.f18329c, bVar2.f18329c);
                return iCompare != 0 ? iCompare : bVar.b.compareTo(bVar2.b);
            case 8:
                return androidx.camera.core.internal.k.b(((com.google.android.exoplayer2.source.rtsp.j) obj).f18749a.f18745c, ((com.google.android.exoplayer2.source.rtsp.j) obj2).f18749a.f18745c);
            case 9:
                return Integer.compare(((com.google.android.exoplayer2.text.cea.d) obj2).b, ((com.google.android.exoplayer2.text.cea.d) obj).b);
            case 10:
                return Integer.compare(((com.google.android.exoplayer2.text.webvtt.d) obj).f19212a.b, ((com.google.android.exoplayer2.text.webvtt.d) obj2).f19212a.b);
            case 11:
                return Long.compare(((com.google.android.exoplayer2.text.webvtt.c) obj).b, ((com.google.android.exoplayer2.text.webvtt.c) obj2).b);
            case 12:
                return ((com.google.android.exoplayer2.o0) obj2).f18085h - ((com.google.android.exoplayer2.o0) obj).f18085h;
            case 13:
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                if (num.intValue() == -1) {
                    return num2.intValue() == -1 ? 0 : -1;
                }
                if (num2.intValue() == -1) {
                    return 1;
                }
                return num.intValue() - num2.intValue();
            case 14:
                com.google.common.collect.j1 j1Var = com.google.android.exoplayer2.trackselection.n.f19277e;
                return 0;
            case 15:
                List list = (List) obj;
                List list2 = (List) obj2;
                int i2 = 18;
                int i3 = 19;
                return com.google.common.collect.f0.f(com.google.android.exoplayer2.trackselection.m.c((com.google.android.exoplayer2.trackselection.m) Collections.max(list, new d2(i2)), (com.google.android.exoplayer2.trackselection.m) Collections.max(list2, new d2(i2)))).a(list.size(), list2.size()).b((com.google.android.exoplayer2.trackselection.m) Collections.max(list, new d2(i3)), (com.google.android.exoplayer2.trackselection.m) Collections.max(list2, new d2(i3)), new d2(i3)).e();
            case 16:
                return ((com.google.android.exoplayer2.trackselection.e) Collections.max((List) obj)).compareTo((com.google.android.exoplayer2.trackselection.e) Collections.max((List) obj2));
            case 17:
                return ((com.google.android.exoplayer2.trackselection.j) ((List) obj).get(0)).compareTo((com.google.android.exoplayer2.trackselection.j) ((List) obj2).get(0));
            case 18:
                return com.google.android.exoplayer2.trackselection.m.c((com.google.android.exoplayer2.trackselection.m) obj, (com.google.android.exoplayer2.trackselection.m) obj2);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                com.google.android.exoplayer2.trackselection.m mVar = (com.google.android.exoplayer2.trackselection.m) obj;
                com.google.android.exoplayer2.trackselection.m mVar2 = (com.google.android.exoplayer2.trackselection.m) obj2;
                boolean z2 = mVar.f19268e;
                int i4 = mVar.f19272i;
                com.google.common.collect.j1 j1VarC = (z2 && mVar.f19271h) ? com.google.android.exoplayer2.trackselection.n.f19277e : com.google.android.exoplayer2.trackselection.n.f19277e.c();
                return com.google.common.collect.h0.f23044a.b(Integer.valueOf(i4), Integer.valueOf(mVar2.f19272i), mVar.f19269f.v ? com.google.android.exoplayer2.trackselection.n.f19277e.c() : com.google.android.exoplayer2.trackselection.n.f19278f).b(Integer.valueOf(mVar.f19273j), Integer.valueOf(mVar2.f19273j), j1VarC).b(Integer.valueOf(i4), Integer.valueOf(mVar2.f19272i), j1VarC).e();
            case 20:
                com.google.android.exoplayer2.ui.x xVar = (com.google.android.exoplayer2.ui.x) obj;
                com.google.android.exoplayer2.ui.x xVar2 = (com.google.android.exoplayer2.ui.x) obj2;
                int iCompare2 = Integer.compare(xVar2.b, xVar.b);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                int iCompareTo = xVar.f19480c.compareTo(xVar2.f19480c);
                return iCompareTo != 0 ? iCompareTo : xVar.f19481d.compareTo(xVar2.f19481d);
            case 21:
                com.google.android.exoplayer2.ui.x xVar3 = (com.google.android.exoplayer2.ui.x) obj;
                com.google.android.exoplayer2.ui.x xVar4 = (com.google.android.exoplayer2.ui.x) obj2;
                int iCompare3 = Integer.compare(xVar4.f19479a, xVar3.f19479a);
                if (iCompare3 != 0) {
                    return iCompare3;
                }
                int iCompareTo2 = xVar4.f19480c.compareTo(xVar3.f19480c);
                return iCompareTo2 != 0 ? iCompareTo2 : xVar4.f19481d.compareTo(xVar3.f19481d);
            case 22:
                return ((com.google.android.exoplayer2.upstream.m0) obj).f19620a - ((com.google.android.exoplayer2.upstream.m0) obj2).f19620a;
            case 23:
                return Float.compare(((com.google.android.exoplayer2.upstream.m0) obj).f19621c, ((com.google.android.exoplayer2.upstream.m0) obj2).f19621c);
            case 24:
                return LogPusherExp.lambda$checkFolderLimit$4((File) obj, (File) obj2);
            case 25:
                String str = (String) obj;
                String str2 = (String) obj2;
                str.getClass();
                String strJ0 = StringsKt.j0(str, "Time :", str);
                Date date = new SimpleDateFormat("dd-MM-yyyy hh:mm:ss").parse(StringsKt.m0(strJ0, ",", strJ0));
                date.getClass();
                str2.getClass();
                String strJ1 = StringsKt.j0(str2, "Time :", str2);
                Date date2 = new SimpleDateFormat("dd-MM-yyyy hh:mm:ss").parse(StringsKt.m0(strJ1, ",", strJ1));
                date2.getClass();
                return date.compareTo(date2);
            case 26:
                in.swiggy.android.mvvm.base.a aVar3 = (in.swiggy.android.mvvm.base.a) obj;
                in.swiggy.android.mvvm.base.a aVar4 = (in.swiggy.android.mvvm.base.a) obj2;
                if ((aVar3 instanceof in.swiggy.android.dish.customisation.viewmodels.e) && (aVar4 instanceof in.swiggy.android.dish.customisation.viewmodels.e) && (z = ((in.swiggy.android.dish.customisation.viewmodels.e) aVar3).f43415g.b) != ((in.swiggy.android.dish.customisation.viewmodels.e) aVar4).f43415g.b) {
                    return z ? -1 : 1;
                }
                return 0;
            default:
                in.swiggy.android.mvvm.base.a aVar5 = (in.swiggy.android.mvvm.base.a) obj;
                in.swiggy.android.mvvm.base.a aVar6 = (in.swiggy.android.mvvm.base.a) obj2;
                if ((aVar5 instanceof in.swiggy.android.dish.customisation.viewmodels.i0) && (aVar6 instanceof in.swiggy.android.dish.customisation.viewmodels.i0)) {
                    return Boolean.compare(((in.swiggy.android.dish.customisation.viewmodels.i0) aVar6).f43451h.b, ((in.swiggy.android.dish.customisation.viewmodels.i0) aVar5).f43451h.b);
                }
                return 0;
        }
    }
}
