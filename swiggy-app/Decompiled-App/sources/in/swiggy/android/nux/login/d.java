package in.swiggy.android.nux.login;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.databinding.m;
import androidx.databinding.n;
import in.swiggy.android.nux.onboarding.e0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.b0;
import kotlin.text.x;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60610a;
    public final /* synthetic */ f b;

    public /* synthetic */ d(f fVar, int i2) {
        this.f60610a = i2;
        this.b = fVar;
    }

    @Override // androidx.databinding.m
    public final void d(int i2, n nVar) {
        int i3 = this.f60610a;
        f fVar = this.b;
        switch (i3) {
            case 0:
                nVar.getClass();
                ObservableField observableField = fVar.U;
                ObservableField observableField2 = fVar.S;
                String str = (String) observableField2.b;
                String strA = str != null ? e0.a(fVar.u4(), fVar.t4(), str, true) : null;
                if (!Intrinsics.e(strA, observableField2.b)) {
                    observableField2.f(strA);
                }
                f.r4(fVar);
                observableField.f(Boolean.FALSE);
                observableField.f(Boolean.TRUE);
                break;
            case 1:
                nVar.getClass();
                String str2 = (String) fVar.T.b;
                if (!com.bumptech.glide.d.a0(str2)) {
                    ((in.swiggy.android.commons.utils.contextservice.b) fVar.V3()).M(f.class, str2);
                }
                break;
            case 2:
                nVar.getClass();
                String str3 = (String) fVar.V.b;
                if (!com.bumptech.glide.d.a0(str3)) {
                    ((in.swiggy.android.commons.utils.contextservice.b) fVar.V3()).M(f.class, str3);
                }
                break;
            default:
                ObservableField observableField3 = fVar.g1;
                String str4 = (String) observableField3.b;
                if (str4 != null && !str4.equals(fVar.U1)) {
                    Character chF = b0.F(0, str4);
                    if (chF != null && chF.charValue() == '+') {
                        String strSubstring = str4.substring(1);
                        if (fVar.C1 || fVar.T1) {
                            fVar.T1 = true;
                            ObservableArrayList observableArrayList = fVar.p1;
                            observableArrayList.clear();
                            if (StringsKt.toIntOrNull(strSubstring) != null) {
                                List list = fVar.y1;
                                ArrayList arrayList = new ArrayList();
                                for (Object obj : list) {
                                    if (x.x(String.valueOf(((in.swiggy.android.nux.onboarding.a) obj).f60867a.f60874a), strSubstring, false)) {
                                        arrayList.add(obj);
                                    }
                                }
                                observableArrayList.addAll(arrayList);
                            } else if (StringsKt.T(strSubstring)) {
                                observableArrayList.addAll(fVar.y1);
                            }
                        }
                        fVar.C1 = true;
                        fVar.v4(strSubstring);
                        f.r4(fVar);
                    } else if (StringsKt.T(str4)) {
                        fVar.v4(str4);
                    } else {
                        observableField3.f("+".concat(str4));
                        in.swiggy.android.logincommon.viewmodels.b bVar = fVar.p0;
                        if (bVar != null) {
                            bVar.f55594c = StringsKt.toIntOrNull(str4);
                        }
                    }
                    fVar.U1 = str4;
                    break;
                }
                break;
        }
    }
}
