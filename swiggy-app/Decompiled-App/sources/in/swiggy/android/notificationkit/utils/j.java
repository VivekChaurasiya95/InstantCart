package in.swiggy.android.notificationkit.utils;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentActivity;
import com.google.firebase.sessions.settings.RemoteSettings;
import defpackage.w;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.dodigitalmenu.ui.activity.DoDigitalMenuActivity;
import in.swiggy.android.print.PrintDocumentActivity;
import in.swiggy.android.print.q;
import in.swiggy.android.print.v;
import in.swiggy.android.swiggylynx.model.address.contacts.GetContactsListRequestPayload;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.widget.multisizemxn.view.GridContainer;
import in.swiggy.dls.componentkit.tabs.MediaItemView;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.x;

/* JADX INFO: loaded from: classes6.dex */
public final class j implements in.swiggy.android.commonsui.ui.fragment.f, in.swiggy.android.dls.imageloading.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60454a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f60455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f60456d;

    public j(Context context, String str) throws Throwable {
        InputStream inputStreamOpen;
        this.f60454a = 8;
        this.b = str;
        this.f60455c = context;
        String str2 = null;
        try {
            if (context != null) {
                try {
                    inputStreamOpen = context.getPackageManager().getResourcesForApplication(str).getAssets().open("api_key.txt");
                    try {
                        String strA = a(inputStreamOpen);
                        if (inputStreamOpen != null) {
                            inputStreamOpen.close();
                        }
                        str2 = strA;
                    } catch (Throwable th) {
                        th = th;
                        if (inputStreamOpen != null) {
                            inputStreamOpen.close();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    inputStreamOpen = null;
                }
            }
        } catch (PackageManager.NameNotFoundException e2) {
            e2.getMessage();
        } catch (IOException e3) {
            e3.getMessage();
        }
        this.f60456d = str2;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0071 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0062 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x007b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x0058 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public static String a(InputStream inputStream) throws Throwable {
        Throwable th;
        IOException e2;
        String strSubstring;
        InputStreamReader inputStreamReader = null;
        BufferedReader bufferedReader = null;
        inputStreamReader = null;
        try {
            InputStreamReader inputStreamReader2 = new InputStreamReader(inputStream, "UTF-8");
            try {
                bufferedReader = new BufferedReader(inputStreamReader2);
                try {
                    String line = bufferedReader.readLine();
                    strSubstring = line;
                    if (line != null) {
                        boolean zStartsWith = line.startsWith("\ufeff");
                        strSubstring = line;
                        if (zStartsWith) {
                            strSubstring = line.substring(1);
                        }
                    }
                    try {
                        inputStreamReader2.close();
                    } catch (IOException e3) {
                        e3.getMessage();
                    }
                    try {
                        bufferedReader.close();
                        return strSubstring;
                    } catch (IOException e4) {
                        e = e4;
                        e.getMessage();
                        return strSubstring;
                    }
                } catch (IOException e5) {
                    e2 = e5;
                    inputStreamReader = inputStreamReader2;
                    try {
                        e2.getMessage();
                        if (inputStreamReader != null) {
                            try {
                                inputStreamReader.close();
                            } catch (IOException e6) {
                                e6.getMessage();
                            }
                        }
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e7) {
                                e = e7;
                                strSubstring = inputStreamReader;
                                e.getMessage();
                                return strSubstring;
                            }
                        }
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        if (inputStreamReader != null) {
                            try {
                                inputStreamReader.close();
                            } catch (IOException e8) {
                                e8.getMessage();
                            }
                        }
                        if (bufferedReader != null) {
                            throw th;
                        }
                        try {
                            bufferedReader.close();
                            throw th;
                        } catch (IOException e9) {
                            e9.getMessage();
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    inputStreamReader = inputStreamReader2;
                    if (inputStreamReader != null) {
                        inputStreamReader.close();
                    }
                    if (bufferedReader != null) {
                        throw th;
                    }
                    bufferedReader.close();
                    throw th;
                }
            } catch (IOException e10) {
                e2 = e10;
                inputStreamReader = inputStreamReader2;
                e2.getMessage();
                if (inputStreamReader != null) {
                    inputStreamReader.close();
                }
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
                return null;
            } catch (Throwable th4) {
                th = th4;
                bufferedReader = null;
            }
        } catch (IOException e11) {
            e2 = e11;
        } catch (Throwable th5) {
            th = th5;
            bufferedReader = null;
        }
    }

    public static GridContainer i(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt instanceof GridContainer) {
                return (GridContainer) childAt;
            }
            if (childAt instanceof ViewGroup) {
                return i((ViewGroup) childAt);
            }
        }
        return null;
    }

    public static void j(FragmentActivity fragmentActivity, in.swiggy.koordinates.core.e eVar) {
        fragmentActivity.getClass();
        eVar.getClass();
        HomeActivity homeActivity = fragmentActivity instanceof HomeActivity ? (HomeActivity) fragmentActivity : null;
        if (homeActivity != null) {
            homeActivity.H1(eVar);
        }
    }

    public void b(String str) {
        in.swiggy.kmm.asseturlbuilder.util.f fVar = in.swiggy.kmm.asseturlbuilder.util.f.f84702d;
        this.f60456d = in.swiggy.android.accounts.utils.b.b((in.swiggy.kmm.asseturlbuilder.util.f) this.f60456d, str);
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public void c() {
        switch (this.f60454a) {
            case 2:
                PrintDocumentActivity printDocumentActivity = (PrintDocumentActivity) this.b;
                in.swiggy.android.analytics.interfaces.a aVar = printDocumentActivity.w;
                if (aVar == null) {
                    Intrinsics.l("swiggyEventHandler");
                    throw null;
                }
                if (aVar == null) {
                    Intrinsics.l("swiggyEventHandler");
                    throw null;
                }
                String str = printDocumentActivity.z;
                Pair pair = new Pair("bl", "IM");
                in.swiggy.android.instamart.repository.k kVar = printDocumentActivity.x;
                if (kVar == null) {
                    Intrinsics.l("storeIdRepository");
                    throw null;
                }
                aVar.d(aVar.v(9999, str, "click-error-cta", "-", p0.g(pair, new Pair("storeID", kVar.d()), new Pair("errorType", (String) this.f60455c), new Pair(EntityTileTextContainer.TITLE, (String) this.f60456d), new Pair("action", printDocumentActivity.a1().getString(v.ok_got_it_txt)), new Pair("doc_type", q.d(printDocumentActivity.C)))));
                printDocumentActivity.finish();
                return;
            default:
                in.swiggy.android.swiggylynx.plugin.contactsplugin.d dVar = (in.swiggy.android.swiggylynx.plugin.contactsplugin.d) this.b;
                dVar.getClass();
                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                AppCompatActivity appCompatActivity = dVar.b;
                intent.setData(Uri.fromParts(Constants.PACKAGE_DIR_NAME, appCompatActivity.getPackageName(), null));
                appCompatActivity.startActivity(intent);
                in.swiggy.android.swiggylynx.plugin.contactsplugin.d.E(dVar, (GetContactsListRequestPayload) this.f60455c, false);
                kotlinx.coroutines.m mVar = (kotlinx.coroutines.m) this.f60456d;
                if (mVar.x()) {
                    kotlin.k kVar2 = Result.b;
                    mVar.resumeWith(Boolean.FALSE);
                    return;
                }
                return;
        }
    }

    public void d(String str) {
        in.swiggy.kmm.asseturlbuilder.util.f fVar = in.swiggy.kmm.asseturlbuilder.util.f.f84702d;
        in.swiggy.kmm.asseturlbuilder.util.f fVar2 = (in.swiggy.kmm.asseturlbuilder.util.f) this.f60456d;
        int i2 = in.swiggy.kmm.asseturlbuilder.util.a.b;
        this.f60456d = in.swiggy.android.accounts.utils.b.b(fVar2, in.swiggy.dls.componentkit.view.recycler.c.d(str, null));
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public void e() {
        switch (this.f60454a) {
            case 2:
                break;
            default:
                kotlinx.coroutines.m mVar = (kotlinx.coroutines.m) this.f60456d;
                if (mVar.x()) {
                    kotlin.k kVar = Result.b;
                    mVar.resumeWith(Boolean.FALSE);
                }
                in.swiggy.android.swiggylynx.plugin.contactsplugin.d.E((in.swiggy.android.swiggylynx.plugin.contactsplugin.d) this.b, (GetContactsListRequestPayload) this.f60455c, true);
                break;
        }
    }

    public void f(String str) {
        in.swiggy.kmm.asseturlbuilder.util.d dVar = in.swiggy.kmm.asseturlbuilder.util.e.f84700c;
        this.f60455c = com.payu.otpparser.d.F("NOT CACHED", str);
    }

    public void g() {
        in.swiggy.android.mvvm.services.g gVar = (in.swiggy.android.mvvm.services.g) this.b;
        if (gVar != null) {
            gVar.f57937m = (Function1) this.f60455c;
        }
        if (gVar != null) {
            gVar.n = (Function1) this.f60456d;
        }
    }

    public in.swiggy.kmm.asseturlbuilder.util.c h() {
        in.swiggy.kmm.asseturlbuilder.util.e eVar;
        in.swiggy.kmm.asseturlbuilder.util.f fVar = (in.swiggy.kmm.asseturlbuilder.util.f) this.f60456d;
        if (fVar == null || fVar == in.swiggy.kmm.asseturlbuilder.util.f.f84702d) {
            fVar = in.swiggy.kmm.asseturlbuilder.util.f.f84703e;
        } else if (((String) this.b) != null || ((eVar = (in.swiggy.kmm.asseturlbuilder.util.e) this.f60455c) != null && eVar != in.swiggy.kmm.asseturlbuilder.util.e.f84700c)) {
            boolean z = fVar.f84693a != "NOT CACHED";
            String str = z ? fVar.f84693a : fVar.b;
            if (str != null && str.length() != 0 && !x.x(str, RemoteSettings.FORWARD_SLASH_STRING, false)) {
                fVar = new in.swiggy.kmm.asseturlbuilder.util.f(z ? w.k(RemoteSettings.FORWARD_SLASH_STRING, fVar.f84693a) : "NOT CACHED", fVar.b != "NOT CACHED" ? w.k(RemoteSettings.FORWARD_SLASH_STRING, fVar.b) : "NOT CACHED");
            }
        }
        return new in.swiggy.kmm.asseturlbuilder.util.c((String) this.b, (in.swiggy.kmm.asseturlbuilder.util.e) this.f60455c, fVar, null, null);
    }

    public void l() {
        in.swiggy.android.mvvm.services.g gVar = (in.swiggy.android.mvvm.services.g) this.b;
        if (gVar != null) {
            gVar.f57937m = null;
            gVar.n = null;
        }
    }

    @Override // in.swiggy.android.dls.imageloading.b
    public void s(Drawable drawable) {
        MediaItemView mediaItemView = (MediaItemView) this.b;
        AppCompatImageView appCompatImageView = (AppCompatImageView) this.f60455c;
        ((AppCompatImageView) mediaItemView.f82109a.f44996e).setVisibility(8);
        appCompatImageView.setImageDrawable(drawable);
        appCompatImageView.setVisibility(0);
    }

    @Override // in.swiggy.android.dls.imageloading.b
    public void u() {
        MediaItemView mediaItemView = (MediaItemView) this.b;
        mediaItemView.a((AppCompatImageView) mediaItemView.f82109a.f44996e, ((in.swiggy.dls.componentkit.tabs.e) this.f60456d).f82134c);
    }

    private final void k() {
    }

    public /* synthetic */ j(int i2, Object obj, Object obj2, Object obj3) {
        this.f60454a = i2;
        this.b = obj;
        this.f60455c = obj2;
        this.f60456d = obj3;
    }

    public /* synthetic */ j() {
        this.f60454a = 7;
    }

    public j(ViewGroup viewGroup, in.swiggy.android.dash.timeline.list.viewModel.l lVar) {
        this.f60454a = 5;
        viewGroup.getClass();
        this.b = viewGroup;
        this.f60455c = lVar;
        this.f60456d = new Handler(Looper.getMainLooper());
    }

    public j(DoDigitalMenuActivity doDigitalMenuActivity, in.swiggy.android.dodigitalmenu.liveupdate.c cVar) {
        this.f60454a = 0;
        this.b = doDigitalMenuActivity;
        this.f60455c = cVar;
        androidx.activity.result.b bVarRegisterForActivityResult = doDigitalMenuActivity.registerForActivityResult(new androidx.activity.result.contract.k(1), new androidx.activity.compose.d(this, 3));
        bVarRegisterForActivityResult.getClass();
        this.f60456d = bVarRegisterForActivityResult;
    }

    public j(in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.apputils.bottombar.d dVar, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar) {
        this.f60454a = 4;
        kVar.getClass();
        dVar.getClass();
        bVar.getClass();
        this.b = kVar;
        this.f60455c = dVar;
        this.f60456d = bVar;
    }
}
