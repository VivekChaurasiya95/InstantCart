package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.permissions;

import androidx.activity.result.contract.k;
import dagger.android.support.DaggerAppCompatActivity;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class e extends b {

    @NotNull
    public static final d Companion = new d();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final DaggerAppCompatActivity f65800f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.play.core.integrity.d f65801g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public SwiggyLynxWebView f65802h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f65803i;

    public e(DaggerAppCompatActivity daggerAppCompatActivity) {
        this.f65800f = daggerAppCompatActivity;
        com.google.android.play.core.integrity.d dVar = new com.google.android.play.core.integrity.d();
        dVar.f22678a = daggerAppCompatActivity.registerForActivityResult(new k(1), new in.swiggy.android.permission.gps.c(this, 1));
        this.f65801g = dVar;
    }
}
