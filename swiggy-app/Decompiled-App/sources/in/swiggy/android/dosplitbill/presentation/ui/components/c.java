package in.swiggy.android.dosplitbill.presentation.ui.components;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.compose.animation.c0;
import androidx.compose.foundation.e0;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.material.k1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.i;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.h2;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.platform.t1;
import androidx.compose.ui.q;
import com.facebook.internal.x;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import defpackage.w;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dosplitbill.data.model.Contact;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public abstract class c {
    /* JADX WARN: Code duplicated, block: B:26:0x004d  */
    /* JADX WARN: Code duplicated, block: B:27:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0058 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x005a  */
    /* JADX WARN: Code duplicated, block: B:32:0x005e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0099  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:55:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:63:0x0107  */
    /* JADX WARN: Code duplicated, block: B:64:0x0122  */
    /* JADX WARN: Code duplicated, block: B:66:0x013f  */
    /* JADX WARN: Code duplicated, block: B:69:0x014c  */
    /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
    public static final void a(Contact contact, int i2, q qVar, m mVar, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        boolean z;
        i0 i0Var;
        q qVar2;
        int i8;
        y1 y1VarW;
        int i9;
        androidx.compose.ui.graphics.painter.c cVarA0;
        String strA;
        q qVarA;
        Context context;
        int iS;
        String str;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean zE;
        Object objU;
        Bitmap bitmap;
        n nVar;
        Long l2;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1261502548);
        if ((i3 & 6) == 0) {
            i5 = i3 | ((i3 & 8) == 0 ? i0Var2.g(contact) : i0Var2.i(contact) ? 4 : 2);
        } else {
            i5 = i3;
        }
        int i10 = i4 & 2;
        if (i10 == 0) {
            if ((i3 & 48) == 0) {
                i6 = i2;
                i5 |= i0Var2.e(i6) ? 32 : 16;
            }
            i7 = i5 | 384;
            if ((i7 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var2.Z(i7 & 1, z)) {
                if (i10 != 0) {
                    i9 = 42;
                } else {
                    i9 = i6;
                }
                cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dosplitbill.a.ic_contact_placeholder, i0Var2, 0);
                strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.dosplitbill.b.select_contact);
                float f2 = i9;
                androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
                qVarA = androidx.compose.ui.draw.n.a(n2.o(nVar2, f2), androidx.compose.foundation.shape.g.f4514a);
                context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
                iS = ((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).S(f2);
                str = contact.f47280d;
                if (str == null && (!StringsKt.T(str))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2 || ((l2 = contact.f47281e) != null && l2.longValue() > 0)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                String str2 = contact.f47278a;
                String str3 = contact.f47280d;
                Long l3 = contact.f47281e;
                boolean zH = i0Var2.h(z3) | i0Var2.i(context);
                if ((i7 & 14) != 4 || ((i7 & 8) != 0 && i0Var2.i(contact))) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                zE = zH | z4 | i0Var2.e(iS);
                objU = i0Var2.U();
                if (zE || objU == l.f6605a) {
                    ContactListItemKt$ContactAvatar$bitmap$2$1 contactListItemKt$ContactAvatar$bitmap$2$1 = new ContactListItemKt$ContactAvatar$bitmap$2$1(z3, context, contact, iS, null);
                    i0Var2.t0(contactListItemKt$ContactAvatar$bitmap$2$1);
                    objU = contactListItemKt$ContactAvatar$bitmap$2$1;
                }
                i0Var = i0Var2;
                bitmap = (Bitmap) t.r(null, str2, str3, l3, (Function2) objU, i0Var, 6).getValue();
                nVar = o.f7679a;
                if (bitmap != null) {
                    i0Var.j0(-457670233);
                    p.b(new i(bitmap), strA, qVarA, nVar, null, i0Var, 24576, 232);
                    i0Var.s(false);
                } else {
                    i0Var.j0(-457459247);
                    p.a(cVarA0, strA, qVarA, null, nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 24584, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    i0Var = i0Var;
                    i0Var.s(false);
                }
                i8 = i9;
                qVar2 = nVar2;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                qVar2 = qVar;
                i8 = i6;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new b(contact, i8, qVar2, i3, i4);
            }
        }
        i5 |= 48;
        i6 = i2;
        i7 = i5 | 384;
        if ((i7 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var2.Z(i7 & 1, z)) {
            if (i10 != 0) {
                i9 = 42;
            } else {
                i9 = i6;
            }
            cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dosplitbill.a.ic_contact_placeholder, i0Var2, 0);
            strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.dosplitbill.b.select_contact);
            float f3 = i9;
            androidx.compose.ui.n nVar3 = androidx.compose.ui.n.b;
            qVarA = androidx.compose.ui.draw.n.a(n2.o(nVar3, f3), androidx.compose.foundation.shape.g.f4514a);
            context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
            iS = ((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).S(f3);
            str = contact.f47280d;
            if (str == null) {
                z2 = false;
            } else {
                z2 = false;
            }
            if (z2) {
                z3 = true;
            } else {
                z3 = true;
            }
            String str4 = contact.f47278a;
            String str5 = contact.f47280d;
            Long l4 = contact.f47281e;
            boolean zH2 = i0Var2.h(z3) | i0Var2.i(context);
            if ((i7 & 14) != 4) {
                z4 = true;
            } else {
                z4 = true;
            }
            zE = zH2 | z4 | i0Var2.e(iS);
            objU = i0Var2.U();
            if (zE) {
                ContactListItemKt$ContactAvatar$bitmap$2$1 contactListItemKt$ContactAvatar$bitmap$2$2 = new ContactListItemKt$ContactAvatar$bitmap$2$1(z3, context, contact, iS, null);
                i0Var2.t0(contactListItemKt$ContactAvatar$bitmap$2$2);
                objU = contactListItemKt$ContactAvatar$bitmap$2$2;
            } else {
                ContactListItemKt$ContactAvatar$bitmap$2$1 contactListItemKt$ContactAvatar$bitmap$2$3 = new ContactListItemKt$ContactAvatar$bitmap$2$1(z3, context, contact, iS, null);
                i0Var2.t0(contactListItemKt$ContactAvatar$bitmap$2$3);
                objU = contactListItemKt$ContactAvatar$bitmap$2$3;
            }
            i0Var = i0Var2;
            bitmap = (Bitmap) t.r(null, str4, str5, l4, (Function2) objU, i0Var, 6).getValue();
            nVar = o.f7679a;
            if (bitmap != null) {
                i0Var.j0(-457670233);
                p.b(new i(bitmap), strA, qVarA, nVar, null, i0Var, 24576, 232);
                i0Var.s(false);
            } else {
                i0Var.j0(-457459247);
                p.a(cVarA0, strA, qVarA, null, nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 24584, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                i0Var = i0Var;
                i0Var.s(false);
            }
            i8 = i9;
            qVar2 = nVar3;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            qVar2 = qVar;
            i8 = i6;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b(contact, i8, qVar2, i3, i4);
        }
    }

    public static final void b(Contact contact, boolean z, Function0 function0, q qVar, m mVar, int i2) {
        i0 i0Var;
        q qVar2;
        function0.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-896363761);
        int i3 = i2 | (i0Var2.g(contact) ? 4 : 2) | (i0Var2.h(z) ? 32 : 16) | (i0Var2.i(function0) ? 256 : 128) | 3072;
        if (i0Var2.Z(i3 & 1, (i3 & 1171) != 1170)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            q qVarG = h2.g(n2.e(nVar, 1.0f), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.dosplitbill.b.split_bill_contact_item));
            boolean z2 = (i3 & 896) == 256;
            Object objU = i0Var2.U();
            if (z2 || objU == l.f6605a) {
                objU = new in.swiggy.android.composer.feature.voiceSearch.ui.f(18, function0);
                i0Var2.t0(objU);
            }
            q qVarL = k.l(j.a(qVarG, t1.a(), new e0(0, (Function0) objU)), 16.0f, 16.0f);
            i2 i2VarA = g2.a(k.f3586a, androidx.compose.ui.b.f6888k, i0Var2, 48);
            int iJ = t.j(i0Var2);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            q qVarD = j.d(i0Var2, qVarL);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function1);
            } else {
                i0Var2.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, i2VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            if (i0Var2.S || !Intrinsics.e(i0Var2.U(), Integer.valueOf(iJ))) {
                w.A(iJ, i0Var2, iJ, function4);
            }
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function5);
            a(contact, 0, null, i0Var2, i3 & 14, 6);
            n1.a(i0Var2, n2.s(nVar, 12.0f));
            r1 r1Var = new r1(1.0f, true);
            a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
            int iJ2 = t.j(i0Var2);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            q qVarD2 = j.d(i0Var2, r1Var);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function1);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function3);
            if (i0Var2.S || !Intrinsics.e(i0Var2.U(), Integer.valueOf(iJ2))) {
                w.A(iJ2, i0Var2, iJ2, function4);
            }
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function5);
            qVar2 = nVar;
            x.g(contact.b, TextStyleV2.BODY1_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var2, 1597872, 0, 8104);
            x.g(contact.f47279c, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var2, 1597872, 0, 8104);
            i0Var = i0Var2;
            i0Var.s(true);
            n1.a(i0Var, n2.s(qVar2, 12.0f));
            e((i3 >> 3) & 14, i0Var, z);
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new defpackage.o(contact, z, function0, qVar2, i2, 14);
        }
    }

    public static final void c(Contact contact, Function0 function0, q qVar, m mVar, int i2) {
        i0 i0Var;
        q qVar2;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1253465648);
        int i3 = i2 | (i0Var2.g(contact) ? 4 : 2) | (i0Var2.i(function0) ? 32 : 16) | 384;
        if (i0Var2.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            q qVarS = n2.s(k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), 86.0f);
            a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.n, i0Var2, 48);
            int iJ = t.j(i0Var2);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            q qVarD = j.d(i0Var2, qVarS);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function1);
            } else {
                i0Var2.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            if (i0Var2.S || !Intrinsics.e(i0Var2.U(), Integer.valueOf(iJ))) {
                w.A(iJ, i0Var2, iJ, function4);
            }
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function5);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iJ2 = t.j(i0Var2);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            q qVarD2 = j.d(i0Var2, nVar);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function1);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD, function2);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function3);
            if (i0Var2.S || !Intrinsics.e(i0Var2.U(), Integer.valueOf(iJ2))) {
                w.A(iJ2, i0Var2, iJ2, function4);
            }
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function5);
            i0Var = i0Var2;
            a(contact, 56, null, i0Var, (i3 & 14) | 48, 4);
            q qVarG = h2.g(androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.w.f3660a.a(n2.o(nVar, 18.0f), androidx.compose.ui.b.f6880c), androidx.compose.foundation.shape.g.f4514a), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.dosplitbill.b.split_bill_remove_contact_button));
            boolean z = (i3 & 112) == 32;
            Object objU = i0Var.U();
            if (z || objU == l.f6605a) {
                objU = new in.swiggy.android.composer.feature.voiceSearch.ui.f(19, function0);
                i0Var.t0(objU);
            }
            q qVarA = j.a(qVarG, t1.a(), new e0(0, (Function0) objU));
            z0 z0VarD2 = r.d(androidx.compose.ui.b.f6882e, false);
            int iJ3 = t.j(i0Var);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            q qVarD3 = j.d(i0Var, qVarA);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ3))) {
                w.A(iJ3, i0Var, iJ3, function4);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
            qVar2 = nVar;
            k1.b(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dosplitbill.a.ic_remove, i0Var, 0), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.dosplitbill.b.remove_contact), n2.o(nVar, 16.0f), androidx.compose.ui.graphics.a0.f7015k, i0Var, 3464, 0);
            i0Var.s(true);
            i0Var.s(true);
            x.g(contact.b, TextStyleV2.BODY1_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGH_EMPHASIS, k.o(n2.s(qVar2, 74.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, new androidx.compose.ui.text.style.j(3), 2, false, null, false, null, null, null, i0Var, 1600944, 0, 8064);
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.calendar.e(i2, 25, qVar2, (Object) contact, (kotlin.f) function0);
        }
    }

    public static final void d(List list, Function1 function1, q qVar, m mVar, int i2) {
        list.getClass();
        function1.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1605236350);
        int i3 = (i0Var.i(list) ? 4 : 2) | i2 | (i0Var.i(function1) ? 32 : 16) | 384;
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.animation.o.d(!list.isEmpty(), null, c0.d(null, 15), c0.n(null, 15), null, androidx.compose.runtime.internal.g.d(1153870426, new androidx.compose.foundation.contextmenu.i(list, function1), i0Var), i0Var, 200064, 18);
            qVar = androidx.compose.ui.n.b;
        } else {
            i0Var.c0();
        }
        q qVar2 = qVar;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new d(list, function1, qVar2, i2, 0);
        }
    }

    public static final void e(final int i2, m mVar, final boolean z) {
        int i3;
        long jA;
        i0 i0Var = (i0) mVar;
        i0Var.l0(128684000);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.h(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            q qVarA = androidx.compose.ui.draw.n.a(n2.o(androidx.compose.ui.n.b, 22.0f), androidx.compose.foundation.shape.g.f4514a);
            if (z) {
                i0Var.j0(-888721241);
                i0Var.j0(468356887);
                jA = com.airbnb.lottie.compose.a.D(i0Var, false, (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b), false);
            } else {
                i0Var.j0(-888720207);
                i0Var.j0(468356887);
                jA = com.airbnb.lottie.compose.a.a(i0Var, false, (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b), false);
            }
            q qVarD = p.d(qVarA, jA, androidx.compose.ui.graphics.i0.b);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.foundation.c0 c0VarA = com.facebook.appevents.j.a(wVar.m1(), 1.0f);
            q qVarG = p.g(qVarD, c0VarA.f2969a, c0VarA.b, androidx.compose.foundation.shape.g.b(12.0f));
            z0 z0VarD = r.d(androidx.compose.ui.b.f6882e, false);
            int iJ = t.j(i0Var);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD2 = j.d(i0Var, qVarG);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            Function2 function2 = androidx.compose.ui.node.f.f7800j;
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ))) {
                w.A(iJ, i0Var, iJ, function2);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            if (z) {
                i0Var.j0(-1888478110);
                in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.orderdetails.utils.b.b;
                if (bVar == null) {
                    bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_tick_16dp);
                    in.swiggy.android.orderdetails.utils.b.b = bVar;
                }
                in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, null, IconColor.COLOR_BACKGROUND_PRIMARY, false, i0Var, 3120, 20);
            } else {
                i0Var.j0(-1893627768);
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dosplitbill.presentation.ui.components.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    c.e(androidx.compose.runtime.j.t(i2 | 1), (m) obj, z);
                    return Unit.f87273a;
                }
            };
        }
    }
}
