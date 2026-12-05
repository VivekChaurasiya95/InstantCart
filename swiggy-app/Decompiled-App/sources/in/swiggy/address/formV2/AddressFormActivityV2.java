package in.swiggy.address.formV2;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.telephony.PhoneNumberUtils;
import android.view.View;
import android.view.Window;
import androidx.activity.result.ActivityResult;
import androidx.activity.u;
import androidx.appcompat.app.v;
import androidx.compose.foundation.layout.z2;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.core.content.FileProvider;
import androidx.core.view.l2;
import androidx.core.view.m2;
import androidx.core.view.n2;
import androidx.core.view.o2;
import androidx.lifecycle.LifecycleOwnerKt;
import dagger.android.support.DaggerAppCompatActivity;
import defpackage.o;
import defpackage.w;
import in.swiggy.address.formV2.statemanagers.common.UpdateSource;
import in.swiggy.address.formV2.statemanagers.common.y;
import in.swiggy.android.addresskit.models.AddressFormConfig;
import in.swiggy.android.addresskit.models.AddressTag;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.dls.theme.ThemeType;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/address/formV2/AddressFormActivityV2;", "Ldagger/android/support/DaggerAppCompatActivity;", "<init>", "()V", "address"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AddressFormActivityV2 extends DaggerAppCompatActivity {
    public static final /* synthetic */ int G = 0;
    public final androidx.activity.result.b A;
    public final androidx.activity.result.b B;
    public final androidx.activity.result.b C;
    public final androidx.activity.result.b D;
    public final androidx.activity.result.b E;
    public final androidx.activity.result.b F;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.commons.utils.a f27801k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public d0 f27802l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.dagger.k f27803m;
    public in.swiggy.android.mxn.feature.floatingwidget.view.a n;
    public final Lazy o;
    public in.swiggy.dls.componentkit.snackbar.helpers.e p;
    public final Lazy q;
    public final in.swiggy.android.permission.b r;
    public final in.swiggy.android.permission.b s;
    public final in.swiggy.android.permission.b t;
    public File u;
    public final q0 v;
    public final Lazy w;
    public final androidx.activity.result.b x;
    public final androidx.activity.result.b y;
    public final androidx.activity.result.b z;

    public AddressFormActivityV2() {
        i iVar = new i(this, q.a(m.class), this);
        Lazy lazy = p.f32020a;
        this.o = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) iVar);
        final int i2 = 0;
        this.q = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.address.formV2.c
            public final /* synthetic */ AddressFormActivityV2 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                AddressFormActivityV2 addressFormActivityV2 = this.b;
                switch (i3) {
                    case 0:
                        int i4 = AddressFormActivityV2.G;
                        return new in.swiggy.address.formV2.actionHandler.b(addressFormActivityV2.D0());
                    default:
                        return kotlinx.coroutines.flow.i.d(addressFormActivityV2.v);
                }
            }
        });
        this.r = new in.swiggy.android.permission.b(this, z.c("android.permission.READ_CONTACTS"));
        this.s = new in.swiggy.android.permission.b(this, z.c("android.permission.RECORD_AUDIO"));
        this.t = new in.swiggy.android.permission.b(this, z.c("android.permission.CAMERA"));
        this.v = kotlinx.coroutines.flow.i.a(null);
        final int i3 = 1;
        this.w = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.address.formV2.c
            public final /* synthetic */ AddressFormActivityV2 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                AddressFormActivityV2 addressFormActivityV2 = this.b;
                switch (i4) {
                    case 0:
                        int i5 = AddressFormActivityV2.G;
                        return new in.swiggy.address.formV2.actionHandler.b(addressFormActivityV2.D0());
                    default:
                        return kotlinx.coroutines.flow.i.d(addressFormActivityV2.v);
                }
            }
        });
        final int i4 = 2;
        final int i5 = 3;
        this.x = registerForActivityResult(new androidx.activity.result.contract.k(i4), new androidx.activity.result.a(this) { // from class: in.swiggy.address.formV2.e
            public final /* synthetic */ AddressFormActivityV2 b;

            {
                this.b = this;
            }

            @Override // androidx.activity.result.a
            public final void a(Object obj) {
                Intent intent;
                String str;
                y yVar;
                File file;
                int i6 = i5;
                AddressFormActivityV2 addressFormActivityV2 = this.b;
                switch (i6) {
                    case 0:
                        ActivityResult activityResult = (ActivityResult) obj;
                        int i7 = AddressFormActivityV2.G;
                        activityResult.getClass();
                        if (activityResult.f189a == -1 && (intent = activityResult.b) != null) {
                            n.w(LifecycleOwnerKt.getLifecycleScope(addressFormActivityV2), o0.f88175a, null, new AddressFormActivityV2$startForModifyAddressArea$1$1$1(addressFormActivityV2, AddressFormActivityV2.E0(intent), null), 2);
                            break;
                        }
                        break;
                    case 1:
                        List list = (List) obj;
                        int i8 = AddressFormActivityV2.G;
                        list.getClass();
                        if (!list.isEmpty()) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                try {
                                    addressFormActivityV2.getContentResolver().takePersistableUriPermission((Uri) it.next(), 1);
                                } catch (SecurityException unused) {
                                }
                            }
                            m mVarD0 = addressFormActivityV2.D0();
                            mVarD0.getClass();
                            mVarD0.f27866g.M3(list);
                        }
                        break;
                    case 2:
                        List list2 = (List) obj;
                        int i9 = AddressFormActivityV2.G;
                        list2.getClass();
                        if (!list2.isEmpty()) {
                            Iterator it2 = list2.iterator();
                            while (it2.hasNext()) {
                                try {
                                    addressFormActivityV2.getContentResolver().takePersistableUriPermission((Uri) it2.next(), 1);
                                } catch (SecurityException unused2) {
                                }
                            }
                            m mVarD1 = addressFormActivityV2.D0();
                            mVarD1.getClass();
                            mVarD1.f27866g.M3(list2);
                        }
                        break;
                    case 3:
                        int i10 = AddressFormActivityV2.G;
                        ((ActivityResult) obj).getClass();
                        if (androidx.compose.ui.graphics.b.a(addressFormActivityV2, "android.permission.READ_CONTACTS") != 0) {
                            addressFormActivityV2.D0().N3(new in.swiggy.android.permission.h(p0.c()));
                            break;
                        }
                        break;
                    case 4:
                        ActivityResult activityResult2 = (ActivityResult) obj;
                        int i11 = AddressFormActivityV2.G;
                        activityResult2.getClass();
                        if (activityResult2.f189a == -1) {
                            Pair pairR = in.swiggy.android.commons.utils.c.R(addressFormActivityV2, activityResult2.b);
                            m mVarD2 = addressFormActivityV2.D0();
                            mVarD2.getClass();
                            try {
                                String strStripSeparators = PhoneNumberUtils.stripSeparators((String) pairR.b);
                                if (strStripSeparators == null) {
                                    strStripSeparators = null;
                                } else if (strStripSeparators.length() > 10) {
                                    strStripSeparators = strStripSeparators.substring(strStripSeparators.length() - 10);
                                }
                                str = strStripSeparators;
                            } catch (Exception unused3) {
                                str = null;
                            }
                            in.swiggy.address.formV2.statemanagers.j jVar = mVarD2.b;
                            String str2 = (String) pairR.f87263a;
                            q0 q0Var = jVar.f28047l;
                            q0 q0Var2 = jVar.f28046k;
                            y yVar2 = y.f27998a;
                            if (str2 == null || str2.length() == 0) {
                                yVar = yVar2;
                                q0Var2.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var2.getValue(), "", null, false, false, UpdateSource.USER_INPUT, yVar, null, 318));
                            } else {
                                q0Var2.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var2.getValue(), str2, null, false, false, UpdateSource.USER_INPUT, in.swiggy.address.formV2.statemanagers.j.M3(str2), null, 318));
                                yVar = yVar2;
                            }
                            if (str == null || str.length() == 0) {
                                q0Var.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var.getValue(), "", null, false, false, UpdateSource.USER_INPUT, yVar, null, 318));
                            } else {
                                q0Var.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var.getValue(), str, null, false, false, UpdateSource.USER_INPUT, in.swiggy.address.formV2.statemanagers.j.N3(str), null, 318));
                            }
                            mVarD2.f27863d.K3(new in.swiggy.address.formV2.statemanagers.common.k(false), (AddressTag) mVarD2.f27862c.f28028k.getValue());
                        }
                        break;
                    case 5:
                        if (((Boolean) obj).booleanValue() && (file = addressFormActivityV2.u) != null) {
                            addressFormActivityV2.D0().R3(z.c(Uri.fromFile(file)));
                        }
                        addressFormActivityV2.u = null;
                        break;
                    default:
                        Uri uri = (Uri) obj;
                        int i12 = AddressFormActivityV2.G;
                        if (uri != null) {
                            try {
                                addressFormActivityV2.getContentResolver().takePersistableUriPermission(uri, 1);
                                break;
                            } catch (SecurityException unused4) {
                            }
                            addressFormActivityV2.D0().R3(z.c(uri));
                        }
                        break;
                }
            }
        });
        this.y = registerForActivityResult(new androidx.activity.result.contract.k(i4), new d(1));
        final int i6 = 4;
        this.z = registerForActivityResult(new androidx.activity.result.contract.k(i4), new androidx.activity.result.a(this) { // from class: in.swiggy.address.formV2.e
            public final /* synthetic */ AddressFormActivityV2 b;

            {
                this.b = this;
            }

            @Override // androidx.activity.result.a
            public final void a(Object obj) {
                Intent intent;
                String str;
                y yVar;
                File file;
                int i7 = i6;
                AddressFormActivityV2 addressFormActivityV2 = this.b;
                switch (i7) {
                    case 0:
                        ActivityResult activityResult = (ActivityResult) obj;
                        int i8 = AddressFormActivityV2.G;
                        activityResult.getClass();
                        if (activityResult.f189a == -1 && (intent = activityResult.b) != null) {
                            n.w(LifecycleOwnerKt.getLifecycleScope(addressFormActivityV2), o0.f88175a, null, new AddressFormActivityV2$startForModifyAddressArea$1$1$1(addressFormActivityV2, AddressFormActivityV2.E0(intent), null), 2);
                            break;
                        }
                        break;
                    case 1:
                        List list = (List) obj;
                        int i9 = AddressFormActivityV2.G;
                        list.getClass();
                        if (!list.isEmpty()) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                try {
                                    addressFormActivityV2.getContentResolver().takePersistableUriPermission((Uri) it.next(), 1);
                                } catch (SecurityException unused) {
                                }
                            }
                            m mVarD0 = addressFormActivityV2.D0();
                            mVarD0.getClass();
                            mVarD0.f27866g.M3(list);
                        }
                        break;
                    case 2:
                        List list2 = (List) obj;
                        int i10 = AddressFormActivityV2.G;
                        list2.getClass();
                        if (!list2.isEmpty()) {
                            Iterator it2 = list2.iterator();
                            while (it2.hasNext()) {
                                try {
                                    addressFormActivityV2.getContentResolver().takePersistableUriPermission((Uri) it2.next(), 1);
                                } catch (SecurityException unused2) {
                                }
                            }
                            m mVarD1 = addressFormActivityV2.D0();
                            mVarD1.getClass();
                            mVarD1.f27866g.M3(list2);
                        }
                        break;
                    case 3:
                        int i11 = AddressFormActivityV2.G;
                        ((ActivityResult) obj).getClass();
                        if (androidx.compose.ui.graphics.b.a(addressFormActivityV2, "android.permission.READ_CONTACTS") != 0) {
                            addressFormActivityV2.D0().N3(new in.swiggy.android.permission.h(p0.c()));
                            break;
                        }
                        break;
                    case 4:
                        ActivityResult activityResult2 = (ActivityResult) obj;
                        int i12 = AddressFormActivityV2.G;
                        activityResult2.getClass();
                        if (activityResult2.f189a == -1) {
                            Pair pairR = in.swiggy.android.commons.utils.c.R(addressFormActivityV2, activityResult2.b);
                            m mVarD2 = addressFormActivityV2.D0();
                            mVarD2.getClass();
                            try {
                                String strStripSeparators = PhoneNumberUtils.stripSeparators((String) pairR.b);
                                if (strStripSeparators == null) {
                                    strStripSeparators = null;
                                } else if (strStripSeparators.length() > 10) {
                                    strStripSeparators = strStripSeparators.substring(strStripSeparators.length() - 10);
                                }
                                str = strStripSeparators;
                            } catch (Exception unused3) {
                                str = null;
                            }
                            in.swiggy.address.formV2.statemanagers.j jVar = mVarD2.b;
                            String str2 = (String) pairR.f87263a;
                            q0 q0Var = jVar.f28047l;
                            q0 q0Var2 = jVar.f28046k;
                            y yVar2 = y.f27998a;
                            if (str2 == null || str2.length() == 0) {
                                yVar = yVar2;
                                q0Var2.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var2.getValue(), "", null, false, false, UpdateSource.USER_INPUT, yVar, null, 318));
                            } else {
                                q0Var2.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var2.getValue(), str2, null, false, false, UpdateSource.USER_INPUT, in.swiggy.address.formV2.statemanagers.j.M3(str2), null, 318));
                                yVar = yVar2;
                            }
                            if (str == null || str.length() == 0) {
                                q0Var.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var.getValue(), "", null, false, false, UpdateSource.USER_INPUT, yVar, null, 318));
                            } else {
                                q0Var.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var.getValue(), str, null, false, false, UpdateSource.USER_INPUT, in.swiggy.address.formV2.statemanagers.j.N3(str), null, 318));
                            }
                            mVarD2.f27863d.K3(new in.swiggy.address.formV2.statemanagers.common.k(false), (AddressTag) mVarD2.f27862c.f28028k.getValue());
                        }
                        break;
                    case 5:
                        if (((Boolean) obj).booleanValue() && (file = addressFormActivityV2.u) != null) {
                            addressFormActivityV2.D0().R3(z.c(Uri.fromFile(file)));
                        }
                        addressFormActivityV2.u = null;
                        break;
                    default:
                        Uri uri = (Uri) obj;
                        int i13 = AddressFormActivityV2.G;
                        if (uri != null) {
                            try {
                                addressFormActivityV2.getContentResolver().takePersistableUriPermission(uri, 1);
                                break;
                            } catch (SecurityException unused4) {
                            }
                            addressFormActivityV2.D0().R3(z.c(uri));
                        }
                        break;
                }
            }
        });
        this.A = registerForActivityResult(new androidx.activity.result.contract.k(i4), new androidx.activity.result.a(this) { // from class: in.swiggy.address.formV2.e
            public final /* synthetic */ AddressFormActivityV2 b;

            {
                this.b = this;
            }

            @Override // androidx.activity.result.a
            public final void a(Object obj) {
                Intent intent;
                String str;
                y yVar;
                File file;
                int i7 = i2;
                AddressFormActivityV2 addressFormActivityV2 = this.b;
                switch (i7) {
                    case 0:
                        ActivityResult activityResult = (ActivityResult) obj;
                        int i8 = AddressFormActivityV2.G;
                        activityResult.getClass();
                        if (activityResult.f189a == -1 && (intent = activityResult.b) != null) {
                            n.w(LifecycleOwnerKt.getLifecycleScope(addressFormActivityV2), o0.f88175a, null, new AddressFormActivityV2$startForModifyAddressArea$1$1$1(addressFormActivityV2, AddressFormActivityV2.E0(intent), null), 2);
                            break;
                        }
                        break;
                    case 1:
                        List list = (List) obj;
                        int i9 = AddressFormActivityV2.G;
                        list.getClass();
                        if (!list.isEmpty()) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                try {
                                    addressFormActivityV2.getContentResolver().takePersistableUriPermission((Uri) it.next(), 1);
                                } catch (SecurityException unused) {
                                }
                            }
                            m mVarD0 = addressFormActivityV2.D0();
                            mVarD0.getClass();
                            mVarD0.f27866g.M3(list);
                        }
                        break;
                    case 2:
                        List list2 = (List) obj;
                        int i10 = AddressFormActivityV2.G;
                        list2.getClass();
                        if (!list2.isEmpty()) {
                            Iterator it2 = list2.iterator();
                            while (it2.hasNext()) {
                                try {
                                    addressFormActivityV2.getContentResolver().takePersistableUriPermission((Uri) it2.next(), 1);
                                } catch (SecurityException unused2) {
                                }
                            }
                            m mVarD1 = addressFormActivityV2.D0();
                            mVarD1.getClass();
                            mVarD1.f27866g.M3(list2);
                        }
                        break;
                    case 3:
                        int i11 = AddressFormActivityV2.G;
                        ((ActivityResult) obj).getClass();
                        if (androidx.compose.ui.graphics.b.a(addressFormActivityV2, "android.permission.READ_CONTACTS") != 0) {
                            addressFormActivityV2.D0().N3(new in.swiggy.android.permission.h(p0.c()));
                            break;
                        }
                        break;
                    case 4:
                        ActivityResult activityResult2 = (ActivityResult) obj;
                        int i12 = AddressFormActivityV2.G;
                        activityResult2.getClass();
                        if (activityResult2.f189a == -1) {
                            Pair pairR = in.swiggy.android.commons.utils.c.R(addressFormActivityV2, activityResult2.b);
                            m mVarD2 = addressFormActivityV2.D0();
                            mVarD2.getClass();
                            try {
                                String strStripSeparators = PhoneNumberUtils.stripSeparators((String) pairR.b);
                                if (strStripSeparators == null) {
                                    strStripSeparators = null;
                                } else if (strStripSeparators.length() > 10) {
                                    strStripSeparators = strStripSeparators.substring(strStripSeparators.length() - 10);
                                }
                                str = strStripSeparators;
                            } catch (Exception unused3) {
                                str = null;
                            }
                            in.swiggy.address.formV2.statemanagers.j jVar = mVarD2.b;
                            String str2 = (String) pairR.f87263a;
                            q0 q0Var = jVar.f28047l;
                            q0 q0Var2 = jVar.f28046k;
                            y yVar2 = y.f27998a;
                            if (str2 == null || str2.length() == 0) {
                                yVar = yVar2;
                                q0Var2.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var2.getValue(), "", null, false, false, UpdateSource.USER_INPUT, yVar, null, 318));
                            } else {
                                q0Var2.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var2.getValue(), str2, null, false, false, UpdateSource.USER_INPUT, in.swiggy.address.formV2.statemanagers.j.M3(str2), null, 318));
                                yVar = yVar2;
                            }
                            if (str == null || str.length() == 0) {
                                q0Var.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var.getValue(), "", null, false, false, UpdateSource.USER_INPUT, yVar, null, 318));
                            } else {
                                q0Var.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var.getValue(), str, null, false, false, UpdateSource.USER_INPUT, in.swiggy.address.formV2.statemanagers.j.N3(str), null, 318));
                            }
                            mVarD2.f27863d.K3(new in.swiggy.address.formV2.statemanagers.common.k(false), (AddressTag) mVarD2.f27862c.f28028k.getValue());
                        }
                        break;
                    case 5:
                        if (((Boolean) obj).booleanValue() && (file = addressFormActivityV2.u) != null) {
                            addressFormActivityV2.D0().R3(z.c(Uri.fromFile(file)));
                        }
                        addressFormActivityV2.u = null;
                        break;
                    default:
                        Uri uri = (Uri) obj;
                        int i13 = AddressFormActivityV2.G;
                        if (uri != null) {
                            try {
                                addressFormActivityV2.getContentResolver().takePersistableUriPermission(uri, 1);
                                break;
                            } catch (SecurityException unused4) {
                            }
                            addressFormActivityV2.D0().R3(z.c(uri));
                        }
                        break;
                }
            }
        });
        final int i7 = 5;
        this.B = registerForActivityResult(new androidx.activity.result.contract.b(i4), new androidx.activity.result.a(this) { // from class: in.swiggy.address.formV2.e
            public final /* synthetic */ AddressFormActivityV2 b;

            {
                this.b = this;
            }

            @Override // androidx.activity.result.a
            public final void a(Object obj) {
                Intent intent;
                String str;
                y yVar;
                File file;
                int i8 = i7;
                AddressFormActivityV2 addressFormActivityV2 = this.b;
                switch (i8) {
                    case 0:
                        ActivityResult activityResult = (ActivityResult) obj;
                        int i9 = AddressFormActivityV2.G;
                        activityResult.getClass();
                        if (activityResult.f189a == -1 && (intent = activityResult.b) != null) {
                            n.w(LifecycleOwnerKt.getLifecycleScope(addressFormActivityV2), o0.f88175a, null, new AddressFormActivityV2$startForModifyAddressArea$1$1$1(addressFormActivityV2, AddressFormActivityV2.E0(intent), null), 2);
                            break;
                        }
                        break;
                    case 1:
                        List list = (List) obj;
                        int i10 = AddressFormActivityV2.G;
                        list.getClass();
                        if (!list.isEmpty()) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                try {
                                    addressFormActivityV2.getContentResolver().takePersistableUriPermission((Uri) it.next(), 1);
                                } catch (SecurityException unused) {
                                }
                            }
                            m mVarD0 = addressFormActivityV2.D0();
                            mVarD0.getClass();
                            mVarD0.f27866g.M3(list);
                        }
                        break;
                    case 2:
                        List list2 = (List) obj;
                        int i11 = AddressFormActivityV2.G;
                        list2.getClass();
                        if (!list2.isEmpty()) {
                            Iterator it2 = list2.iterator();
                            while (it2.hasNext()) {
                                try {
                                    addressFormActivityV2.getContentResolver().takePersistableUriPermission((Uri) it2.next(), 1);
                                } catch (SecurityException unused2) {
                                }
                            }
                            m mVarD1 = addressFormActivityV2.D0();
                            mVarD1.getClass();
                            mVarD1.f27866g.M3(list2);
                        }
                        break;
                    case 3:
                        int i12 = AddressFormActivityV2.G;
                        ((ActivityResult) obj).getClass();
                        if (androidx.compose.ui.graphics.b.a(addressFormActivityV2, "android.permission.READ_CONTACTS") != 0) {
                            addressFormActivityV2.D0().N3(new in.swiggy.android.permission.h(p0.c()));
                            break;
                        }
                        break;
                    case 4:
                        ActivityResult activityResult2 = (ActivityResult) obj;
                        int i13 = AddressFormActivityV2.G;
                        activityResult2.getClass();
                        if (activityResult2.f189a == -1) {
                            Pair pairR = in.swiggy.android.commons.utils.c.R(addressFormActivityV2, activityResult2.b);
                            m mVarD2 = addressFormActivityV2.D0();
                            mVarD2.getClass();
                            try {
                                String strStripSeparators = PhoneNumberUtils.stripSeparators((String) pairR.b);
                                if (strStripSeparators == null) {
                                    strStripSeparators = null;
                                } else if (strStripSeparators.length() > 10) {
                                    strStripSeparators = strStripSeparators.substring(strStripSeparators.length() - 10);
                                }
                                str = strStripSeparators;
                            } catch (Exception unused3) {
                                str = null;
                            }
                            in.swiggy.address.formV2.statemanagers.j jVar = mVarD2.b;
                            String str2 = (String) pairR.f87263a;
                            q0 q0Var = jVar.f28047l;
                            q0 q0Var2 = jVar.f28046k;
                            y yVar2 = y.f27998a;
                            if (str2 == null || str2.length() == 0) {
                                yVar = yVar2;
                                q0Var2.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var2.getValue(), "", null, false, false, UpdateSource.USER_INPUT, yVar, null, 318));
                            } else {
                                q0Var2.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var2.getValue(), str2, null, false, false, UpdateSource.USER_INPUT, in.swiggy.address.formV2.statemanagers.j.M3(str2), null, 318));
                                yVar = yVar2;
                            }
                            if (str == null || str.length() == 0) {
                                q0Var.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var.getValue(), "", null, false, false, UpdateSource.USER_INPUT, yVar, null, 318));
                            } else {
                                q0Var.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var.getValue(), str, null, false, false, UpdateSource.USER_INPUT, in.swiggy.address.formV2.statemanagers.j.N3(str), null, 318));
                            }
                            mVarD2.f27863d.K3(new in.swiggy.address.formV2.statemanagers.common.k(false), (AddressTag) mVarD2.f27862c.f28028k.getValue());
                        }
                        break;
                    case 5:
                        if (((Boolean) obj).booleanValue() && (file = addressFormActivityV2.u) != null) {
                            addressFormActivityV2.D0().R3(z.c(Uri.fromFile(file)));
                        }
                        addressFormActivityV2.u = null;
                        break;
                    default:
                        Uri uri = (Uri) obj;
                        int i14 = AddressFormActivityV2.G;
                        if (uri != null) {
                            try {
                                addressFormActivityV2.getContentResolver().takePersistableUriPermission(uri, 1);
                                break;
                            } catch (SecurityException unused4) {
                            }
                            addressFormActivityV2.D0().R3(z.c(uri));
                        }
                        break;
                }
            }
        });
        final int i8 = 6;
        this.C = registerForActivityResult(new androidx.activity.result.contract.b(i3), new androidx.activity.result.a(this) { // from class: in.swiggy.address.formV2.e
            public final /* synthetic */ AddressFormActivityV2 b;

            {
                this.b = this;
            }

            @Override // androidx.activity.result.a
            public final void a(Object obj) {
                Intent intent;
                String str;
                y yVar;
                File file;
                int i9 = i8;
                AddressFormActivityV2 addressFormActivityV2 = this.b;
                switch (i9) {
                    case 0:
                        ActivityResult activityResult = (ActivityResult) obj;
                        int i10 = AddressFormActivityV2.G;
                        activityResult.getClass();
                        if (activityResult.f189a == -1 && (intent = activityResult.b) != null) {
                            n.w(LifecycleOwnerKt.getLifecycleScope(addressFormActivityV2), o0.f88175a, null, new AddressFormActivityV2$startForModifyAddressArea$1$1$1(addressFormActivityV2, AddressFormActivityV2.E0(intent), null), 2);
                            break;
                        }
                        break;
                    case 1:
                        List list = (List) obj;
                        int i11 = AddressFormActivityV2.G;
                        list.getClass();
                        if (!list.isEmpty()) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                try {
                                    addressFormActivityV2.getContentResolver().takePersistableUriPermission((Uri) it.next(), 1);
                                } catch (SecurityException unused) {
                                }
                            }
                            m mVarD0 = addressFormActivityV2.D0();
                            mVarD0.getClass();
                            mVarD0.f27866g.M3(list);
                        }
                        break;
                    case 2:
                        List list2 = (List) obj;
                        int i12 = AddressFormActivityV2.G;
                        list2.getClass();
                        if (!list2.isEmpty()) {
                            Iterator it2 = list2.iterator();
                            while (it2.hasNext()) {
                                try {
                                    addressFormActivityV2.getContentResolver().takePersistableUriPermission((Uri) it2.next(), 1);
                                } catch (SecurityException unused2) {
                                }
                            }
                            m mVarD1 = addressFormActivityV2.D0();
                            mVarD1.getClass();
                            mVarD1.f27866g.M3(list2);
                        }
                        break;
                    case 3:
                        int i13 = AddressFormActivityV2.G;
                        ((ActivityResult) obj).getClass();
                        if (androidx.compose.ui.graphics.b.a(addressFormActivityV2, "android.permission.READ_CONTACTS") != 0) {
                            addressFormActivityV2.D0().N3(new in.swiggy.android.permission.h(p0.c()));
                            break;
                        }
                        break;
                    case 4:
                        ActivityResult activityResult2 = (ActivityResult) obj;
                        int i14 = AddressFormActivityV2.G;
                        activityResult2.getClass();
                        if (activityResult2.f189a == -1) {
                            Pair pairR = in.swiggy.android.commons.utils.c.R(addressFormActivityV2, activityResult2.b);
                            m mVarD2 = addressFormActivityV2.D0();
                            mVarD2.getClass();
                            try {
                                String strStripSeparators = PhoneNumberUtils.stripSeparators((String) pairR.b);
                                if (strStripSeparators == null) {
                                    strStripSeparators = null;
                                } else if (strStripSeparators.length() > 10) {
                                    strStripSeparators = strStripSeparators.substring(strStripSeparators.length() - 10);
                                }
                                str = strStripSeparators;
                            } catch (Exception unused3) {
                                str = null;
                            }
                            in.swiggy.address.formV2.statemanagers.j jVar = mVarD2.b;
                            String str2 = (String) pairR.f87263a;
                            q0 q0Var = jVar.f28047l;
                            q0 q0Var2 = jVar.f28046k;
                            y yVar2 = y.f27998a;
                            if (str2 == null || str2.length() == 0) {
                                yVar = yVar2;
                                q0Var2.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var2.getValue(), "", null, false, false, UpdateSource.USER_INPUT, yVar, null, 318));
                            } else {
                                q0Var2.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var2.getValue(), str2, null, false, false, UpdateSource.USER_INPUT, in.swiggy.address.formV2.statemanagers.j.M3(str2), null, 318));
                                yVar = yVar2;
                            }
                            if (str == null || str.length() == 0) {
                                q0Var.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var.getValue(), "", null, false, false, UpdateSource.USER_INPUT, yVar, null, 318));
                            } else {
                                q0Var.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var.getValue(), str, null, false, false, UpdateSource.USER_INPUT, in.swiggy.address.formV2.statemanagers.j.N3(str), null, 318));
                            }
                            mVarD2.f27863d.K3(new in.swiggy.address.formV2.statemanagers.common.k(false), (AddressTag) mVarD2.f27862c.f28028k.getValue());
                        }
                        break;
                    case 5:
                        if (((Boolean) obj).booleanValue() && (file = addressFormActivityV2.u) != null) {
                            addressFormActivityV2.D0().R3(z.c(Uri.fromFile(file)));
                        }
                        addressFormActivityV2.u = null;
                        break;
                    default:
                        Uri uri = (Uri) obj;
                        int i15 = AddressFormActivityV2.G;
                        if (uri != null) {
                            try {
                                addressFormActivityV2.getContentResolver().takePersistableUriPermission(uri, 1);
                                break;
                            } catch (SecurityException unused4) {
                            }
                            addressFormActivityV2.D0().R3(z.c(uri));
                        }
                        break;
                }
            }
        });
        this.D = registerForActivityResult(new androidx.activity.result.contract.d(2), new androidx.activity.result.a(this) { // from class: in.swiggy.address.formV2.e
            public final /* synthetic */ AddressFormActivityV2 b;

            {
                this.b = this;
            }

            @Override // androidx.activity.result.a
            public final void a(Object obj) {
                Intent intent;
                String str;
                y yVar;
                File file;
                int i9 = i3;
                AddressFormActivityV2 addressFormActivityV2 = this.b;
                switch (i9) {
                    case 0:
                        ActivityResult activityResult = (ActivityResult) obj;
                        int i10 = AddressFormActivityV2.G;
                        activityResult.getClass();
                        if (activityResult.f189a == -1 && (intent = activityResult.b) != null) {
                            n.w(LifecycleOwnerKt.getLifecycleScope(addressFormActivityV2), o0.f88175a, null, new AddressFormActivityV2$startForModifyAddressArea$1$1$1(addressFormActivityV2, AddressFormActivityV2.E0(intent), null), 2);
                            break;
                        }
                        break;
                    case 1:
                        List list = (List) obj;
                        int i11 = AddressFormActivityV2.G;
                        list.getClass();
                        if (!list.isEmpty()) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                try {
                                    addressFormActivityV2.getContentResolver().takePersistableUriPermission((Uri) it.next(), 1);
                                } catch (SecurityException unused) {
                                }
                            }
                            m mVarD0 = addressFormActivityV2.D0();
                            mVarD0.getClass();
                            mVarD0.f27866g.M3(list);
                        }
                        break;
                    case 2:
                        List list2 = (List) obj;
                        int i12 = AddressFormActivityV2.G;
                        list2.getClass();
                        if (!list2.isEmpty()) {
                            Iterator it2 = list2.iterator();
                            while (it2.hasNext()) {
                                try {
                                    addressFormActivityV2.getContentResolver().takePersistableUriPermission((Uri) it2.next(), 1);
                                } catch (SecurityException unused2) {
                                }
                            }
                            m mVarD1 = addressFormActivityV2.D0();
                            mVarD1.getClass();
                            mVarD1.f27866g.M3(list2);
                        }
                        break;
                    case 3:
                        int i13 = AddressFormActivityV2.G;
                        ((ActivityResult) obj).getClass();
                        if (androidx.compose.ui.graphics.b.a(addressFormActivityV2, "android.permission.READ_CONTACTS") != 0) {
                            addressFormActivityV2.D0().N3(new in.swiggy.android.permission.h(p0.c()));
                            break;
                        }
                        break;
                    case 4:
                        ActivityResult activityResult2 = (ActivityResult) obj;
                        int i14 = AddressFormActivityV2.G;
                        activityResult2.getClass();
                        if (activityResult2.f189a == -1) {
                            Pair pairR = in.swiggy.android.commons.utils.c.R(addressFormActivityV2, activityResult2.b);
                            m mVarD2 = addressFormActivityV2.D0();
                            mVarD2.getClass();
                            try {
                                String strStripSeparators = PhoneNumberUtils.stripSeparators((String) pairR.b);
                                if (strStripSeparators == null) {
                                    strStripSeparators = null;
                                } else if (strStripSeparators.length() > 10) {
                                    strStripSeparators = strStripSeparators.substring(strStripSeparators.length() - 10);
                                }
                                str = strStripSeparators;
                            } catch (Exception unused3) {
                                str = null;
                            }
                            in.swiggy.address.formV2.statemanagers.j jVar = mVarD2.b;
                            String str2 = (String) pairR.f87263a;
                            q0 q0Var = jVar.f28047l;
                            q0 q0Var2 = jVar.f28046k;
                            y yVar2 = y.f27998a;
                            if (str2 == null || str2.length() == 0) {
                                yVar = yVar2;
                                q0Var2.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var2.getValue(), "", null, false, false, UpdateSource.USER_INPUT, yVar, null, 318));
                            } else {
                                q0Var2.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var2.getValue(), str2, null, false, false, UpdateSource.USER_INPUT, in.swiggy.address.formV2.statemanagers.j.M3(str2), null, 318));
                                yVar = yVar2;
                            }
                            if (str == null || str.length() == 0) {
                                q0Var.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var.getValue(), "", null, false, false, UpdateSource.USER_INPUT, yVar, null, 318));
                            } else {
                                q0Var.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var.getValue(), str, null, false, false, UpdateSource.USER_INPUT, in.swiggy.address.formV2.statemanagers.j.N3(str), null, 318));
                            }
                            mVarD2.f27863d.K3(new in.swiggy.address.formV2.statemanagers.common.k(false), (AddressTag) mVarD2.f27862c.f28028k.getValue());
                        }
                        break;
                    case 5:
                        if (((Boolean) obj).booleanValue() && (file = addressFormActivityV2.u) != null) {
                            addressFormActivityV2.D0().R3(z.c(Uri.fromFile(file)));
                        }
                        addressFormActivityV2.u = null;
                        break;
                    default:
                        Uri uri = (Uri) obj;
                        int i15 = AddressFormActivityV2.G;
                        if (uri != null) {
                            try {
                                addressFormActivityV2.getContentResolver().takePersistableUriPermission(uri, 1);
                                break;
                            } catch (SecurityException unused4) {
                            }
                            addressFormActivityV2.D0().R3(z.c(uri));
                        }
                        break;
                }
            }
        });
        this.E = registerForActivityResult(new androidx.activity.result.contract.d(3), new androidx.activity.result.a(this) { // from class: in.swiggy.address.formV2.e
            public final /* synthetic */ AddressFormActivityV2 b;

            {
                this.b = this;
            }

            @Override // androidx.activity.result.a
            public final void a(Object obj) {
                Intent intent;
                String str;
                y yVar;
                File file;
                int i9 = i4;
                AddressFormActivityV2 addressFormActivityV2 = this.b;
                switch (i9) {
                    case 0:
                        ActivityResult activityResult = (ActivityResult) obj;
                        int i10 = AddressFormActivityV2.G;
                        activityResult.getClass();
                        if (activityResult.f189a == -1 && (intent = activityResult.b) != null) {
                            n.w(LifecycleOwnerKt.getLifecycleScope(addressFormActivityV2), o0.f88175a, null, new AddressFormActivityV2$startForModifyAddressArea$1$1$1(addressFormActivityV2, AddressFormActivityV2.E0(intent), null), 2);
                            break;
                        }
                        break;
                    case 1:
                        List list = (List) obj;
                        int i11 = AddressFormActivityV2.G;
                        list.getClass();
                        if (!list.isEmpty()) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                try {
                                    addressFormActivityV2.getContentResolver().takePersistableUriPermission((Uri) it.next(), 1);
                                } catch (SecurityException unused) {
                                }
                            }
                            m mVarD0 = addressFormActivityV2.D0();
                            mVarD0.getClass();
                            mVarD0.f27866g.M3(list);
                        }
                        break;
                    case 2:
                        List list2 = (List) obj;
                        int i12 = AddressFormActivityV2.G;
                        list2.getClass();
                        if (!list2.isEmpty()) {
                            Iterator it2 = list2.iterator();
                            while (it2.hasNext()) {
                                try {
                                    addressFormActivityV2.getContentResolver().takePersistableUriPermission((Uri) it2.next(), 1);
                                } catch (SecurityException unused2) {
                                }
                            }
                            m mVarD1 = addressFormActivityV2.D0();
                            mVarD1.getClass();
                            mVarD1.f27866g.M3(list2);
                        }
                        break;
                    case 3:
                        int i13 = AddressFormActivityV2.G;
                        ((ActivityResult) obj).getClass();
                        if (androidx.compose.ui.graphics.b.a(addressFormActivityV2, "android.permission.READ_CONTACTS") != 0) {
                            addressFormActivityV2.D0().N3(new in.swiggy.android.permission.h(p0.c()));
                            break;
                        }
                        break;
                    case 4:
                        ActivityResult activityResult2 = (ActivityResult) obj;
                        int i14 = AddressFormActivityV2.G;
                        activityResult2.getClass();
                        if (activityResult2.f189a == -1) {
                            Pair pairR = in.swiggy.android.commons.utils.c.R(addressFormActivityV2, activityResult2.b);
                            m mVarD2 = addressFormActivityV2.D0();
                            mVarD2.getClass();
                            try {
                                String strStripSeparators = PhoneNumberUtils.stripSeparators((String) pairR.b);
                                if (strStripSeparators == null) {
                                    strStripSeparators = null;
                                } else if (strStripSeparators.length() > 10) {
                                    strStripSeparators = strStripSeparators.substring(strStripSeparators.length() - 10);
                                }
                                str = strStripSeparators;
                            } catch (Exception unused3) {
                                str = null;
                            }
                            in.swiggy.address.formV2.statemanagers.j jVar = mVarD2.b;
                            String str2 = (String) pairR.f87263a;
                            q0 q0Var = jVar.f28047l;
                            q0 q0Var2 = jVar.f28046k;
                            y yVar2 = y.f27998a;
                            if (str2 == null || str2.length() == 0) {
                                yVar = yVar2;
                                q0Var2.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var2.getValue(), "", null, false, false, UpdateSource.USER_INPUT, yVar, null, 318));
                            } else {
                                q0Var2.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var2.getValue(), str2, null, false, false, UpdateSource.USER_INPUT, in.swiggy.address.formV2.statemanagers.j.M3(str2), null, 318));
                                yVar = yVar2;
                            }
                            if (str == null || str.length() == 0) {
                                q0Var.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var.getValue(), "", null, false, false, UpdateSource.USER_INPUT, yVar, null, 318));
                            } else {
                                q0Var.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var.getValue(), str, null, false, false, UpdateSource.USER_INPUT, in.swiggy.address.formV2.statemanagers.j.N3(str), null, 318));
                            }
                            mVarD2.f27863d.K3(new in.swiggy.address.formV2.statemanagers.common.k(false), (AddressTag) mVarD2.f27862c.f28028k.getValue());
                        }
                        break;
                    case 5:
                        if (((Boolean) obj).booleanValue() && (file = addressFormActivityV2.u) != null) {
                            addressFormActivityV2.D0().R3(z.c(Uri.fromFile(file)));
                        }
                        addressFormActivityV2.u = null;
                        break;
                    default:
                        Uri uri = (Uri) obj;
                        int i15 = AddressFormActivityV2.G;
                        if (uri != null) {
                            try {
                                addressFormActivityV2.getContentResolver().takePersistableUriPermission(uri, 1);
                                break;
                            } catch (SecurityException unused4) {
                            }
                            addressFormActivityV2.D0().R3(z.c(uri));
                        }
                        break;
                }
            }
        });
        this.F = registerForActivityResult(new androidx.activity.result.contract.k(i4), new d(0));
    }

    public static AddressFormConfig E0(Intent intent) {
        AddressFormConfig addressFormConfig = Build.VERSION.SDK_INT >= 33 ? (AddressFormConfig) intent.getParcelableExtra("extra_address_form_config", AddressFormConfig.class) : (AddressFormConfig) intent.getParcelableExtra("extra_address_form_config");
        if (addressFormConfig != null) {
            return addressFormConfig;
        }
        com.google.gson.internal.c.t("AddressFormConfig is required");
        return null;
    }

    public final kotlinx.coroutines.flow.p0 C0() {
        return (kotlinx.coroutines.flow.p0) this.w.getF87262a();
    }

    public final m D0() {
        return (m) this.o.getF87262a();
    }

    public final void H0(androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-2071634064);
        int i3 = (i0Var.i(this) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            float fA = z2.h(androidx.compose.foundation.layout.c.d(i0Var), i0Var).a();
            boolean zD = i0Var.d(fA);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zD || objU == w0Var) {
                objU = Float.valueOf(dVar.v0(fA) + dVar.v0(28.0f));
                i0Var.t0(objU);
            }
            float fFloatValue = ((Number) objU).floatValue();
            Float fValueOf = Float.valueOf(fFloatValue);
            boolean zI = i0Var.i(this) | i0Var.i(view) | i0Var.d(fFloatValue);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new AddressFormActivityV2$observeActionEvents$1$1(this, view, fFloatValue, null);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var, fValueOf, (Function2) objU2);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b(this, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0037  */
    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean z;
        int i2;
        ThemeType themeType;
        com.facebook.appevents.cloudbridge.c m2Var;
        u.b(this);
        Intent intent = getIntent();
        intent.getClass();
        AddressFormConfig addressFormConfigE0 = E0(intent);
        q0 q0Var = this.v;
        q0Var.getClass();
        q0Var.l(null, addressFormConfigE0);
        super.onCreate(bundle);
        BusinessLine businessLine = addressFormConfigE0.getBusinessLine();
        BusinessLine businessLine2 = BusinessLine.Dineout;
        final int i3 = 0;
        final int i4 = 1;
        if (businessLine != businessLine2) {
            z = false;
        } else {
            d0 d0Var = this.f27802l;
            if (d0Var == null) {
                Intrinsics.l("themeManager");
                throw null;
            }
            if (d0Var.i()) {
                z = true;
            } else {
                z = false;
            }
        }
        in.swiggy.android.commons.utils.a aVar = this.f27801k;
        final int i5 = 2;
        if (businessLine == businessLine2) {
            if (aVar == null) {
                Intrinsics.l("appBuildDetails");
                throw null;
            }
            AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) aVar).a();
            appTypeA.getClass();
            if (businessLine == BusinessLine.Instamart || com.bumptech.glide.d.c0(appTypeA)) {
                i2 = in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light;
            } else if (businessLine == businessLine2) {
                ThemeType themeType2 = z ? ThemeType.DINEOUT_DARK : ThemeType.DINEOUT_LIGHT;
                themeType2.getClass();
                int i6 = in.swiggy.android.dlsutils.c.f45336a[themeType2.ordinal()];
                if (i6 != 1) {
                    i2 = i6 != 2 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
                } else {
                    i2 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
                }
            } else {
                i2 = com.bumptech.glide.d.h0(appTypeA) ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Toing : in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
            }
        } else {
            if (aVar == null) {
                Intrinsics.l("appBuildDetails");
                throw null;
            }
            AppType appTypeA2 = ((in.swiggy.android.dependencyconfig.d) aVar).a();
            appTypeA2.getClass();
            if (businessLine == BusinessLine.Instamart || com.bumptech.glide.d.c0(appTypeA2)) {
                i2 = in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light;
            } else {
                i2 = com.bumptech.glide.d.h0(appTypeA2) ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Toing : in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
            }
        }
        setTheme(i2);
        if (businessLine == businessLine2) {
            Window window = getWindow();
            v vVar = new v(getWindow().getDecorView());
            int i7 = Build.VERSION.SDK_INT;
            if (i7 >= 35) {
                m2Var = new o2(window, vVar);
            } else if (i7 >= 30) {
                m2Var = new n2(window, vVar);
            } else {
                m2Var = i7 >= 26 ? new m2(window, vVar) : new l2(window, vVar);
            }
            boolean z2 = !z;
            m2Var.Z(z2);
            m2Var.Y(z2);
        }
        in.swiggy.android.commons.utils.a aVar2 = this.f27801k;
        if (aVar2 == null) {
            Intrinsics.l("appBuildDetails");
            throw null;
        }
        AppType appTypeA3 = ((in.swiggy.android.dependencyconfig.d) aVar2).a();
        appTypeA3.getClass();
        if (businessLine == BusinessLine.Instamart || com.bumptech.glide.d.c0(appTypeA3)) {
            themeType = ThemeType.INSTAMART_LIGHT;
        } else if (businessLine == businessLine2) {
            themeType = z ? ThemeType.DINEOUT_DARK : ThemeType.DINEOUT_LIGHT;
        } else {
            themeType = com.bumptech.glide.d.h0(appTypeA3) ? ThemeType.TOING : ThemeType.DEFAULT;
        }
        ThemeType themeType3 = themeType;
        D0().P3();
        androidx.activity.compose.m.a(this, new androidx.compose.runtime.internal.f(new o(businessLine, this, themeType3, z, 3), true, -103354357));
        n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AddressFormActivityV2$observeNavigationEvents$1(this, null), 3);
        n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AddressFormActivityV2$observePermissionRequests$1(this, null), 3);
        this.r.d().observe(this, new com.moengage.sdk.debugger.e(1, new Function1(this) { // from class: in.swiggy.address.formV2.a
            public final /* synthetic */ AddressFormActivityV2 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i8 = i3;
                in.swiggy.android.permission.g gVar = in.swiggy.android.permission.g.f62162a;
                AddressFormActivityV2 addressFormActivityV2 = this.b;
                in.swiggy.android.permission.j jVar = (in.swiggy.android.permission.j) obj;
                switch (i8) {
                    case 0:
                        int i9 = AddressFormActivityV2.G;
                        m mVarD0 = addressFormActivityV2.D0();
                        jVar.getClass();
                        mVarD0.N3(jVar);
                        break;
                    case 1:
                        int i10 = AddressFormActivityV2.G;
                        m mVarD1 = addressFormActivityV2.D0();
                        jVar.getClass();
                        mVarD1.getClass();
                        if (jVar.equals(gVar)) {
                            mVarD1.f27864e.M3();
                        } else if ((jVar instanceof in.swiggy.android.permission.h) || (jVar instanceof in.swiggy.android.permission.i)) {
                            q0 q0Var2 = mVarD1.w;
                            Boolean bool = Boolean.TRUE;
                            q0Var2.getClass();
                            q0Var2.l(null, bool);
                            in.swiggy.address.formV2.analytics.b bVar = mVarD1.f27868i;
                            bVar.getClass();
                            in.swiggy.address.formV2.analytics.b.j(bVar, "audio-permission-card", null, null, 12);
                        }
                        break;
                    default:
                        int i11 = AddressFormActivityV2.G;
                        m mVarD2 = addressFormActivityV2.D0();
                        jVar.getClass();
                        mVarD2.getClass();
                        if (!jVar.equals(gVar) && ((jVar instanceof in.swiggy.android.permission.h) || (jVar instanceof in.swiggy.android.permission.i))) {
                            in.swiggy.address.formV2.analytics.b bVar2 = mVarD2.f27868i;
                            bVar2.getClass();
                            in.swiggy.address.formV2.analytics.b.j(bVar2, "impression-grant-permission-camera", null, null, 14);
                            q0 q0Var3 = mVarD2.f27866g.q;
                            Boolean bool2 = Boolean.TRUE;
                            q0Var3.getClass();
                            q0Var3.l(null, bool2);
                        }
                        if (jVar.equals(gVar)) {
                            File file = new File(addressFormActivityV2.getFilesDir(), "images");
                            file.mkdirs();
                            File file2 = new File(file, w.h(System.currentTimeMillis(), "addr_img_", ".jpg"));
                            Uri uriForFile = FileProvider.getUriForFile(addressFormActivityV2, addressFormActivityV2.getPackageName() + ".provider", file2);
                            addressFormActivityV2.u = file2;
                            try {
                                androidx.activity.result.b bVar3 = addressFormActivityV2.B;
                                uriForFile.getClass();
                                bVar3.a(uriForFile);
                            } catch (ActivityNotFoundException unused) {
                                addressFormActivityV2.u = null;
                            }
                        }
                        break;
                }
                return Unit.f87273a;
            }
        }));
        n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AddressFormActivityV2$observePermissionRequests$3(this, null), 3);
        this.s.d().observe(this, new com.moengage.sdk.debugger.e(1, new Function1(this) { // from class: in.swiggy.address.formV2.a
            public final /* synthetic */ AddressFormActivityV2 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i8 = i4;
                in.swiggy.android.permission.g gVar = in.swiggy.android.permission.g.f62162a;
                AddressFormActivityV2 addressFormActivityV2 = this.b;
                in.swiggy.android.permission.j jVar = (in.swiggy.android.permission.j) obj;
                switch (i8) {
                    case 0:
                        int i9 = AddressFormActivityV2.G;
                        m mVarD0 = addressFormActivityV2.D0();
                        jVar.getClass();
                        mVarD0.N3(jVar);
                        break;
                    case 1:
                        int i10 = AddressFormActivityV2.G;
                        m mVarD1 = addressFormActivityV2.D0();
                        jVar.getClass();
                        mVarD1.getClass();
                        if (jVar.equals(gVar)) {
                            mVarD1.f27864e.M3();
                        } else if ((jVar instanceof in.swiggy.android.permission.h) || (jVar instanceof in.swiggy.android.permission.i)) {
                            q0 q0Var2 = mVarD1.w;
                            Boolean bool = Boolean.TRUE;
                            q0Var2.getClass();
                            q0Var2.l(null, bool);
                            in.swiggy.address.formV2.analytics.b bVar = mVarD1.f27868i;
                            bVar.getClass();
                            in.swiggy.address.formV2.analytics.b.j(bVar, "audio-permission-card", null, null, 12);
                        }
                        break;
                    default:
                        int i11 = AddressFormActivityV2.G;
                        m mVarD2 = addressFormActivityV2.D0();
                        jVar.getClass();
                        mVarD2.getClass();
                        if (!jVar.equals(gVar) && ((jVar instanceof in.swiggy.android.permission.h) || (jVar instanceof in.swiggy.android.permission.i))) {
                            in.swiggy.address.formV2.analytics.b bVar2 = mVarD2.f27868i;
                            bVar2.getClass();
                            in.swiggy.address.formV2.analytics.b.j(bVar2, "impression-grant-permission-camera", null, null, 14);
                            q0 q0Var3 = mVarD2.f27866g.q;
                            Boolean bool2 = Boolean.TRUE;
                            q0Var3.getClass();
                            q0Var3.l(null, bool2);
                        }
                        if (jVar.equals(gVar)) {
                            File file = new File(addressFormActivityV2.getFilesDir(), "images");
                            file.mkdirs();
                            File file2 = new File(file, w.h(System.currentTimeMillis(), "addr_img_", ".jpg"));
                            Uri uriForFile = FileProvider.getUriForFile(addressFormActivityV2, addressFormActivityV2.getPackageName() + ".provider", file2);
                            addressFormActivityV2.u = file2;
                            try {
                                androidx.activity.result.b bVar3 = addressFormActivityV2.B;
                                uriForFile.getClass();
                                bVar3.a(uriForFile);
                            } catch (ActivityNotFoundException unused) {
                                addressFormActivityV2.u = null;
                            }
                        }
                        break;
                }
                return Unit.f87273a;
            }
        }));
        n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AddressFormActivityV2$observePermissionRequests$5(this, null), 3);
        this.t.d().observe(this, new com.moengage.sdk.debugger.e(1, new Function1(this) { // from class: in.swiggy.address.formV2.a
            public final /* synthetic */ AddressFormActivityV2 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i8 = i5;
                in.swiggy.android.permission.g gVar = in.swiggy.android.permission.g.f62162a;
                AddressFormActivityV2 addressFormActivityV2 = this.b;
                in.swiggy.android.permission.j jVar = (in.swiggy.android.permission.j) obj;
                switch (i8) {
                    case 0:
                        int i9 = AddressFormActivityV2.G;
                        m mVarD0 = addressFormActivityV2.D0();
                        jVar.getClass();
                        mVarD0.N3(jVar);
                        break;
                    case 1:
                        int i10 = AddressFormActivityV2.G;
                        m mVarD1 = addressFormActivityV2.D0();
                        jVar.getClass();
                        mVarD1.getClass();
                        if (jVar.equals(gVar)) {
                            mVarD1.f27864e.M3();
                        } else if ((jVar instanceof in.swiggy.android.permission.h) || (jVar instanceof in.swiggy.android.permission.i)) {
                            q0 q0Var2 = mVarD1.w;
                            Boolean bool = Boolean.TRUE;
                            q0Var2.getClass();
                            q0Var2.l(null, bool);
                            in.swiggy.address.formV2.analytics.b bVar = mVarD1.f27868i;
                            bVar.getClass();
                            in.swiggy.address.formV2.analytics.b.j(bVar, "audio-permission-card", null, null, 12);
                        }
                        break;
                    default:
                        int i11 = AddressFormActivityV2.G;
                        m mVarD2 = addressFormActivityV2.D0();
                        jVar.getClass();
                        mVarD2.getClass();
                        if (!jVar.equals(gVar) && ((jVar instanceof in.swiggy.android.permission.h) || (jVar instanceof in.swiggy.android.permission.i))) {
                            in.swiggy.address.formV2.analytics.b bVar2 = mVarD2.f27868i;
                            bVar2.getClass();
                            in.swiggy.address.formV2.analytics.b.j(bVar2, "impression-grant-permission-camera", null, null, 14);
                            q0 q0Var3 = mVarD2.f27866g.q;
                            Boolean bool2 = Boolean.TRUE;
                            q0Var3.getClass();
                            q0Var3.l(null, bool2);
                        }
                        if (jVar.equals(gVar)) {
                            File file = new File(addressFormActivityV2.getFilesDir(), "images");
                            file.mkdirs();
                            File file2 = new File(file, w.h(System.currentTimeMillis(), "addr_img_", ".jpg"));
                            Uri uriForFile = FileProvider.getUriForFile(addressFormActivityV2, addressFormActivityV2.getPackageName() + ".provider", file2);
                            addressFormActivityV2.u = file2;
                            try {
                                androidx.activity.result.b bVar3 = addressFormActivityV2.B;
                                uriForFile.getClass();
                                bVar3.a(uriForFile);
                            } catch (ActivityNotFoundException unused) {
                                addressFormActivityV2.u = null;
                            }
                        }
                        break;
                }
                return Unit.f87273a;
            }
        }));
    }
}
