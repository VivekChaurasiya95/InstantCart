package in.swiggy.android.feature.diagnostics.filestorage;

import android.content.Context;
import androidx.work.impl.model.j;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.base.activities.MvvmSwiggyBaseActivity;
import in.swiggy.android.dagger.i;
import in.swiggy.android.dagger.w1;
import in.swiggy.android.dataencryption.userdetails.g;
import in.swiggy.android.mvvm.e;
import in.swiggy.android.t;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/feature/diagnostics/filestorage/FileStorageListingActivity;", "Lin/swiggy/android/base/activities/MvvmSwiggyBaseActivity;", "<init>", "()V", "in/swiggy/android/menu/header/s", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FileStorageListingActivity extends MvvmSwiggyBaseActivity {
    public static final /* synthetic */ int D = 0;
    public g A;
    public e B;
    public a C;

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final in.swiggy.android.mvvm.base.a C0() {
        if (this.C == null) {
            if (this.w == null) {
                this.w = new b(this);
            }
            j jVar = this.w;
            jVar.getClass();
            b bVar = (b) jVar;
            g gVar = this.A;
            if (gVar == null) {
                Intrinsics.l("userDetailsUseCase");
                throw null;
            }
            e eVar = this.B;
            if (eVar == null) {
                Intrinsics.l("injectService");
                throw null;
            }
            this.C = new a(bVar, gVar, eVar);
            Context applicationContext = getApplicationContext();
            applicationContext.getClass();
            SwiggyApplication swiggyApplication = (SwiggyApplication) applicationContext;
            this.y = swiggyApplication;
            i iVarU = swiggyApplication.u();
            if (iVarU != null) {
                a aVar = this.C;
                if (aVar == null) {
                    Intrinsics.l("fileStorageActivityViewModel");
                    throw null;
                }
                ((w1) iVarU).Z(aVar);
            }
        }
        a aVar2 = this.C;
        if (aVar2 != null) {
            return aVar2;
        }
        Intrinsics.l("fileStorageActivityViewModel");
        throw null;
    }

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final int D0() {
        return t.activity_file_storage;
    }

    @Override // in.swiggy.android.commoninterfaces.b
    public final String l() {
        return "file_storage";
    }
}
