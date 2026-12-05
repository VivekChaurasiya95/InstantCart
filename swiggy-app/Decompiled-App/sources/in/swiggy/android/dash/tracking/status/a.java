package in.swiggy.android.dash.tracking.status;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fragment f41340a;
    public final IFeatureFlags b;

    public a(Fragment fragment, IFeatureFlags iFeatureFlags) {
        fragment.getClass();
        iFeatureFlags.getClass();
        this.f41340a = fragment;
        this.b = iFeatureFlags;
    }

    public final void a(Uri uri) {
        PackageManager packageManager;
        Context context;
        Intent intent = new Intent("android.intent.action.DIAL", uri);
        Fragment fragment = this.f41340a;
        Context context2 = fragment.getContext();
        if (context2 == null || (packageManager = context2.getPackageManager()) == null || intent.resolveActivity(packageManager) == null || (context = fragment.getContext()) == null) {
            return;
        }
        context.startActivity(intent);
    }
}
