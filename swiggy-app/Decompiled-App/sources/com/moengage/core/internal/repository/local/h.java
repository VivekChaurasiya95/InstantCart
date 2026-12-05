package com.moengage.core.internal.repository.local;

import androidx.compose.ui.node.c1;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24520a;
    public final /* synthetic */ c1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.moengage.core.internal.model.database.entity.d f24521c;

    public /* synthetic */ h(c1 c1Var, com.moengage.core.internal.model.database.entity.d dVar, int i2) {
        this.f24520a = i2;
        this.b = c1Var;
        this.f24521c = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24520a;
        com.moengage.core.internal.model.database.entity.d dVar = this.f24521c;
        c1 c1Var = this.b;
        switch (i2) {
            case 0:
                StringBuilder sb = new StringBuilder();
                sb.append((String) c1Var.f7783g);
                sb.append(" addEvent() Event \n: ");
                String str = dVar.f24323c;
                str.getClass();
                try {
                    String string = JSONObjectInstrumentation.toString(new JSONObject(str), 4);
                    string.getClass();
                    str = string;
                } catch (JSONException unused) {
                }
                sb.append(str);
                return sb.toString();
            default:
                return ((String) c1Var.f7783g) + " deleteDataPoint() : Deleting data point: " + dVar;
        }
    }
}
