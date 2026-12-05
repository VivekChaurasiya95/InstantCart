package in.swiggy.android.mndutils.locationintelligence;

import android.content.Context;
import android.location.LocationManager;
import com.facebook.appevents.c;
import in.swiggy.android.mndutils.n;
import in.swiggy.koordinates.compass.core.b;
import in.swiggy.koordinates.compass.core.dataModels.j;
import in.swiggy.koordinates.compass.core.dataModels.l;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f57181a;
    public final n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f57182c;

    public a(b bVar, n nVar) {
        bVar.getClass();
        this.f57181a = bVar;
        this.b = nVar;
        this.f57182c = true;
    }

    public final Boolean a() {
        if (!this.f57182c) {
            return null;
        }
        n nVar = this.b;
        if (!c.f((Context) nVar.b, (LocationManager) nVar.f57224c)) {
            this.f57182c = false;
            return null;
        }
        if (((j) ((in.swiggy.koordinates.compass.impl.c) this.f57181a).f85010f.getValue()).b instanceof l) {
            this.f57182c = false;
            return Boolean.TRUE;
        }
        this.f57182c = false;
        return Boolean.FALSE;
    }
}
