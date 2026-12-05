package com.moengage.sdk.debugger.internal.viewmodel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.moengage.core.internal.model.t;
import com.moengage.sdk.debugger.internal.model.DebuggerStatus;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends ViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24881a;
    public final t b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.moengage.sdk.debugger.internal.repository.a f24882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f24883d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MutableLiveData f24884e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MutableLiveData f24885f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MutableLiveData f24886g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final MutableLiveData f24887h;

    public d(int i2, t tVar, com.moengage.sdk.debugger.internal.repository.a aVar) {
        tVar.getClass();
        this.f24881a = i2;
        this.b = tVar;
        this.f24882c = aVar;
        this.f24883d = "SDKDebugger_2.2.0_DebuggerViewModel";
        this.f24884e = new MutableLiveData(DebuggerStatus.LOADING);
        this.f24885f = new MutableLiveData();
        this.f24886g = new MutableLiveData();
        this.f24887h = new MutableLiveData();
        tVar.c().f(new c(this, 0));
    }
}
