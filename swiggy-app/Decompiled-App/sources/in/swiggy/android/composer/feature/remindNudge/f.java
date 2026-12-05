package in.swiggy.android.composer.feature.remindNudge;

import android.content.Context;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.p;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.n;
import androidx.compose.ui.node.g;
import androidx.compose.ui.q;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.font.t;
import androidx.compose.ui.text.s0;
import in.swiggy.android.commonsui.ui.h;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.compose.theme.g0;
import in.swiggy.android.dls.compose.theme.l0;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.tejas.feature.tracking.remindNudge.model.HalfCardSectionInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final class f implements kotlin.jvm.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f38838a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f38839c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f38840d;

    public f(List list, int i2, Context context, int i3) {
        this.f38838a = list;
        this.b = i2;
        this.f38839c = context;
        this.f38840d = i3;
    }

    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        androidx.compose.foundation.lazy.d dVar = (androidx.compose.foundation.lazy.d) obj;
        int iIntValue = ((Number) obj2).intValue();
        m mVar = (m) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        int i2 = (iIntValue2 & 6) == 0 ? (((i0) mVar).g(dVar) ? 4 : 2) | iIntValue2 : iIntValue2;
        if ((iIntValue2 & 48) == 0) {
            i2 |= ((i0) mVar).e(iIntValue) ? 32 : 16;
        }
        i0 i0Var = (i0) mVar;
        if (i0Var.Z(i2 & 1, (i2 & 147) != 146)) {
            HalfCardSectionInfo halfCardSectionInfo = (HalfCardSectionInfo) this.f38838a.get(iIntValue);
            i0Var.j0(-646727212);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            n nVar = n.b;
            q qVarE = n2.e(nVar, 1.0f);
            i2 i2VarA = g2.a(k.f3586a, fVar, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarE);
            g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            String imageId = halfCardSectionInfo.getImageId();
            if (imageId == null) {
                imageId = "";
            }
            boolean zG = i0Var.g(imageId);
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (zG || objU == w0Var) {
                String imageId2 = halfCardSectionInfo.getImageId();
                String str = imageId2 == null ? "" : imageId2;
                Context context = this.f38839c;
                int i3 = this.b;
                objU = in.swiggy.android.commons.utils.imageutil.g.j(context, str, i3, i3, false, true, false, null, false, false, 1920);
                i0Var.t0(objU);
            }
            String str2 = (String) objU;
            q qVarS = n2.s(n2.g(nVar, 16.0f), 16.0f);
            int i4 = h.ic_dbb_placeholder;
            String imageId3 = halfCardSectionInfo.getImageId();
            if (imageId3 == null) {
                imageId3 = "";
            }
            String strF = in.swiggy.android.commons.utils.imageutil.g.f(imageId3, false, null, 56);
            int i5 = this.b;
            in.swiggy.android.composer.common.g.f(str2, i5, i5, o.b, i4, i4, null, qVarS, strF, i0Var, 14158848);
            String message = halfCardSectionInfo.getMessage();
            if (message == null) {
                message = "";
            }
            Pattern patternCompile = Pattern.compile("\\[\\[.*?\\]\\]");
            StringBuffer stringBuffer = new StringBuffer();
            Matcher matcher = patternCompile.matcher(message);
            StringBuilder sb = new StringBuilder(16);
            new ArrayList();
            ArrayList arrayList = new ArrayList();
            new ArrayList();
            while (matcher.find()) {
                stringBuffer.setLength(0);
                String strGroup = matcher.group();
                strGroup.getClass();
                String strSubstring = strGroup.substring(2, strGroup.length() - 2);
                matcher.appendReplacement(stringBuffer, strSubstring);
                String string = stringBuffer.toString();
                string.getClass();
                sb.append(string);
                arrayList.add(new androidx.compose.ui.text.c(null, sb.length() - strSubstring.length(), sb.length(), 8, new s0(0L, 0L, t.f8456j, null, null, null, null, 0L, null, null, null, 0L, null, null, 65531)));
            }
            stringBuffer.setLength(0);
            matcher.appendTail(stringBuffer);
            String string2 = stringBuffer.toString();
            string2.getClass();
            sb.append(string2);
            String string3 = sb.toString();
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                arrayList2.add(((androidx.compose.ui.text.c) arrayList.get(i6)).a(sb.length()));
            }
            androidx.compose.ui.text.h hVar = new androidx.compose.ui.text.h(string3, arrayList2);
            i0Var.j0(1076531830);
            g0 g0Var = (g0) i0Var.k(l0.f44793a);
            i0Var.s(false);
            b1 b1Var = g0Var.f44743l;
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            b1 b1VarB = b1.b(b1Var, wVar.j(), 0L, null, null, 0L, 0, 0L, null, null, 16777214);
            i0Var.j0(1043118094);
            d0 d0Var = (d0) i0Var.k(e0.f44707a);
            i0Var.s(false);
            d0Var.getClass();
            in.swiggy.android.commons.utils.c.q(hVar, k.o(nVar, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, null, null, b1VarB, false, i0Var, 0, 3120, 382972);
            String trailingIcon = halfCardSectionInfo.getTrailingIcon();
            if (trailingIcon == null || StringsKt.T(trailingIcon)) {
                i0Var.j0(-911061564);
            } else {
                i0Var.j0(-898618102);
                boolean zG2 = i0Var.g(halfCardSectionInfo.getTrailingIcon());
                Object objU2 = i0Var.U();
                if (zG2 || objU2 == w0Var) {
                    String trailingIcon2 = halfCardSectionInfo.getTrailingIcon();
                    objU2 = in.swiggy.android.commons.utils.imageutil.g.j(this.f38839c, trailingIcon2 == null ? "" : trailingIcon2, 0, this.f38840d, false, true, false, null, false, false, 1920);
                    i0Var.t0(objU2);
                }
                i0Var.g0(802312941, halfCardSectionInfo.getImageId());
                p.a(coil.compose.b.h((String) objU2, i0Var, 0), null, k.o(n2.u(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 110.0f, 1, n2.g(nVar, 15.0f)), 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), androidx.compose.ui.b.f6881d, o.f7680c, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 28080, 96);
                i0Var.s(false);
            }
            i0Var.s(false);
            i0Var.s(true);
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        return Unit.f87273a;
    }
}
