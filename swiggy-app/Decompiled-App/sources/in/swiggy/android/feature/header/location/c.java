package in.swiggy.android.feature.header.location;

import android.content.Intent;
import android.view.LayoutInflater;
import androidx.appcompat.app.AppCompatActivity;
import in.swiggy.android.activities.SearchLocationActivityV3;
import in.swiggy.android.addresskit.models.SearchLocationV3MetaData;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.mvvm.services.m;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements in.swiggy.android.commonapp_kit.feature.header.location.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AppCompatActivity f48933a;

    public c(AppCompatActivity appCompatActivity) {
        appCompatActivity.getClass();
        this.f48933a = appCompatActivity;
    }

    @Override // in.swiggy.android.commonapp_kit.feature.header.location.a
    public final void b(boolean z, BusinessLine businessLine) {
        businessLine.getClass();
        LayoutInflater.Factory factory = this.f48933a;
        m mVar = factory instanceof m ? (m) factory : null;
        if (mVar != null) {
            Intent intent = new Intent(mVar.getActivity(), (Class<?>) SearchLocationActivityV3.class);
            intent.putExtra("search_location_v3_meta_data", new SearchLocationV3MetaData(false, false, false, false, businessLine, null, 8, null));
            mVar.C(intent, 145);
        }
    }
}
