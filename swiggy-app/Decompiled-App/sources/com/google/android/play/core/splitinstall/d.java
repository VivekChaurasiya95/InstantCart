package com.google.android.play.core.splitinstall;

import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import androidx.camera.core.impl.f1;
import com.google.android.play.core.splitinstall.internal.q;
import com.google.android.play.core.splitinstall.internal.s;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends s {
    public final /* synthetic */ Collection b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f22774c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f1 f22775d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.tasks.i f22776e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f f22777f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar, com.google.android.gms.tasks.i iVar, ArrayList arrayList, ArrayList arrayList2, f1 f1Var, com.google.android.gms.tasks.i iVar2) {
        super(iVar);
        this.f22777f = fVar;
        this.b = arrayList;
        this.f22774c = arrayList2;
        this.f22775d = f1Var;
        this.f22776e = iVar2;
    }

    @Override // com.google.android.play.core.splitinstall.internal.s
    public final void a() {
        com.google.android.gms.tasks.i iVar = this.f22776e;
        f fVar = this.f22777f;
        f1 f1Var = this.f22775d;
        Collection<String> collection = this.b;
        ArrayList arrayList = new ArrayList(collection.size());
        for (String str : collection) {
            Bundle bundle = new Bundle();
            bundle.putString("module_name", str);
            arrayList.add(bundle);
        }
        ArrayList<String> arrayList2 = this.f22774c;
        ArrayList arrayList3 = new ArrayList(arrayList2.size());
        for (String str2 : arrayList2) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("language", str2);
            arrayList3.add(bundle2);
        }
        arrayList.addAll(arrayList3);
        try {
            f1Var.f1450a.add(new q(2, System.currentTimeMillis()));
            fVar.b.f22797m.f0(fVar.f22781a, arrayList, f.a(f1Var), new e(fVar, iVar));
        } catch (RemoteException e2) {
            com.google.android.play.core.appupdate.internal.l lVar = f.f22779c;
            Object[] objArr = {collection, arrayList2};
            lVar.getClass();
            if (Log.isLoggable("PlayCore", 6)) {
                LogInstrumentation.e("PlayCore", com.google.android.play.core.appupdate.internal.l.g(lVar.b, "startInstall(%s,%s)", objArr), e2);
            }
            iVar.c(new RuntimeException(e2));
        }
    }
}
