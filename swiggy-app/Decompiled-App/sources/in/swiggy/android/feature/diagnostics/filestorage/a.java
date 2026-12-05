package in.swiggy.android.feature.diagnostics.filestorage;

import android.os.Bundle;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.base.g;
import in.swiggy.android.mvvm.e;
import in.swiggy.android.mvvm.services.m;
import io.reactivex.internal.operators.flowable.t;
import io.reactivex.schedulers.f;
import java.io.File;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends g {
    public final b D;
    public final in.swiggy.android.dataencryption.userdetails.g E;
    public final e F;
    public final ObservableArrayList G;
    public final ObservableBoolean H;

    public a(b bVar, in.swiggy.android.dataencryption.userdetails.g gVar, e eVar) {
        gVar.getClass();
        eVar.getClass();
        this.D = bVar;
        this.E = gVar;
        this.F = eVar;
        this.G = new ObservableArrayList();
        this.H = new ObservableBoolean(true);
    }

    @Override // in.swiggy.android.base.g
    public final void m4(Bundle bundle) {
        super.m4(bundle);
        File dataDir = ((m) this.D.f12629a).getF30397e().getDataDir();
        dataDir.getClass();
        io.reactivex.disposables.a aVar = this.v;
        com.airbnb.lottie.e eVar = new com.airbnb.lottie.e(6, dataDir, this);
        int i2 = io.reactivex.d.f86431a;
        aVar.b(new t(eVar).p(f.f86927c).i(io.reactivex.android.schedulers.b.a()).l(new in.swiggy.android.feature.collection.compose.d(new in.swiggy.android.dodigitalmenu.navigator.b(this, 16), 2), new in.swiggy.android.feature.collection.compose.d(new in.swiggy.android.dosplitbill.presentation.ui.b(15), 3)));
    }

    @Override // in.swiggy.android.base.g
    public final void n4() {
        in.swiggy.android.analytics.gtm.c cVarT = b4().t("file_storage", "impression_file_storage", "-", 9999);
        cVarT.getClass();
        b4().p(cVarT);
    }

    public final File p4() {
        File filesDir = ((m) this.D.f12629a).getF30397e().getFilesDir();
        filesDir.getClass();
        File file = new File(filesDir, "diagnostics");
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, "user_data_logs.txt");
    }
}
