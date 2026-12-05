package androidx.core.app;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class j1 implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f9627a = new ArrayList();
    public final Context b;

    public j1(Context context) {
        this.b = context;
    }

    public static j1 d(Context context) {
        return new j1(context);
    }

    public final void a(Intent intent) {
        ComponentName component = intent.getComponent();
        if (component == null) {
            component = intent.resolveActivity(this.b.getPackageManager());
        }
        if (component != null) {
            b(component);
        }
        this.f9627a.add(intent);
    }

    public final void b(ComponentName componentName) {
        Context context = this.b;
        ArrayList arrayList = this.f9627a;
        int size = arrayList.size();
        try {
            for (Intent intentX = com.facebook.appevents.internal.e.x(context, componentName); intentX != null; intentX = com.facebook.appevents.internal.e.x(context, intentX.getComponent())) {
                arrayList.add(size, intentX);
            }
        } catch (PackageManager.NameNotFoundException e2) {
            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            com.google.gson.internal.c.q(e2);
        }
    }

    public final void c(AppCompatActivity appCompatActivity) {
        Intent supportParentActivityIntent = appCompatActivity.getSupportParentActivityIntent();
        if (supportParentActivityIntent == null) {
            supportParentActivityIntent = com.facebook.appevents.internal.e.y(appCompatActivity);
        }
        if (supportParentActivityIntent != null) {
            ComponentName component = supportParentActivityIntent.getComponent();
            if (component == null) {
                component = supportParentActivityIntent.resolveActivity(this.b.getPackageManager());
            }
            b(component);
            this.f9627a.add(supportParentActivityIntent);
        }
    }

    public final void f() {
        ArrayList arrayList = this.f9627a;
        if (arrayList.isEmpty()) {
            defpackage.e.f("No intents added to TaskStackBuilder; cannot startActivities");
            return;
        }
        Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        this.b.startActivities(intentArr, null);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f9627a.iterator();
    }
}
