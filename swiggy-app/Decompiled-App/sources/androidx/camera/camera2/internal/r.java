package androidx.camera.camera2.internal;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraManager;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f1183a;
    public final androidx.camera.camera2.internal.concurrent.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.camera.core.impl.b f1184c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.camera.core.impl.a0 f1185d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.camera.camera2.internal.compat.r f1186e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f1187f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final s1 f1188g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f1189h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap f1190i = new HashMap();

    public r(Context context, androidx.camera.core.impl.b bVar, androidx.camera.core.q qVar, long j2) throws InitializationException {
        String strQ;
        this.f1183a = context;
        this.f1184c = bVar;
        androidx.camera.camera2.internal.compat.r rVarA = androidx.camera.camera2.internal.compat.r.a(context, bVar.b);
        this.f1186e = rVarA;
        this.f1188g = s1.b(context);
        try {
            ArrayList<String> arrayList = new ArrayList();
            in.swiggy.android.mndutils.n nVar = rVarA.f1030a;
            nVar.getClass();
            try {
                List<String> listAsList = Arrays.asList(((CameraManager) nVar.b).getCameraIdList());
                if (qVar == null) {
                    Iterator it = listAsList.iterator();
                    while (it.hasNext()) {
                        arrayList.add((String) it.next());
                    }
                } else {
                    try {
                        strQ = com.google.android.gms.ads.y.q(rVarA, qVar.b(), listAsList);
                    } catch (IllegalStateException unused) {
                        strQ = null;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (String str : listAsList) {
                        if (!str.equals(strQ)) {
                            arrayList2.add(b(str));
                        }
                    }
                    Iterator it2 = qVar.a(arrayList2).iterator();
                    while (it2.hasNext()) {
                        arrayList.add(((androidx.camera.core.impl.u) it2.next()).b());
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (String str2 : arrayList) {
                    if (str2.equals("0") || str2.equals("1")) {
                        arrayList3.add(str2);
                    } else if (in.swiggy.android.dish.dishviewmodels.s.F(this.f1186e, str2)) {
                        arrayList3.add(str2);
                    } else {
                        in.swiggy.android.instamart_widgets.di.b.s("Camera2CameraFactory", "Camera " + str2 + " is filtered out because its capabilities do not contain REQUEST_AVAILABLE_CAPABILITIES_BACKWARD_COMPATIBLE.");
                    }
                }
                this.f1187f = arrayList3;
                androidx.camera.camera2.internal.concurrent.a aVar = new androidx.camera.camera2.internal.concurrent.a(this.f1186e);
                this.b = aVar;
                androidx.camera.core.impl.a0 a0Var = new androidx.camera.core.impl.a0(aVar);
                this.f1185d = a0Var;
                ((ArrayList) aVar.f1041c).add(a0Var);
                this.f1189h = j2;
            } catch (CameraAccessException e2) {
                throw new CameraAccessExceptionCompat(e2);
            }
        } catch (CameraAccessExceptionCompat e3) {
            throw new InitializationException(new CameraUnavailableException(e3));
        } catch (CameraUnavailableException e4) {
            throw new InitializationException(e4);
        }
    }

    public final g0 a(String str) throws CameraUnavailableException {
        if (!this.f1187f.contains(str)) {
            com.google.gson.internal.c.t("The given camera id is not on the available camera id list.");
            return null;
        }
        j0 j0VarB = b(str);
        androidx.camera.core.impl.b bVar = this.f1184c;
        return new g0(this.f1183a, this.f1186e, str, j0VarB, this.b, this.f1185d, bVar.f1422a, bVar.b, this.f1188g, this.f1189h);
    }

    public final j0 b(String str) throws CameraUnavailableException {
        HashMap map = this.f1190i;
        try {
            j0 j0Var = (j0) map.get(str);
            if (j0Var != null) {
                return j0Var;
            }
            j0 j0Var2 = new j0(this.f1186e, str);
            map.put(str, j0Var2);
            return j0Var2;
        } catch (CameraAccessExceptionCompat e2) {
            throw new CameraUnavailableException(e2);
        }
    }
}
