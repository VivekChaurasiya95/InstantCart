package com.moengage.analytics.internal.events;

import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.p;
import com.facebook.internal.x;
import com.moengage.core.internal.model.i;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.j;
import kotlinx.serialization.internal.a0;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23850a = 1;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f23851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f23852d;

    public /* synthetic */ c(int i2, String str, a0 a0Var) {
        this.b = i2;
        this.f23851c = str;
        this.f23852d = a0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f23850a;
        Object obj = this.f23852d;
        Object obj2 = this.f23851c;
        int i3 = this.b;
        switch (i2) {
            case 0:
                StringBuilder sb = new StringBuilder("Core_EventHandler trackEvent() : Can't track ");
                ((p) obj2).getClass();
                sb.append(((i) obj).f24340a);
                sb.append(" size of ");
                sb.append(i3);
                return sb.toString();
            default:
                String str = (String) obj2;
                a0 a0Var = (a0) obj;
                SerialDescriptor[] serialDescriptorArr = new SerialDescriptor[i3];
                for (int i4 = 0; i4 < i3; i4++) {
                    serialDescriptorArr[i4] = x.w(str + FilenameUtils.EXTENSION_SEPARATOR + a0Var.f88546e[i4], j.f88495e, new SerialDescriptor[0]);
                }
                return serialDescriptorArr;
        }
    }

    public /* synthetic */ c(p pVar, i iVar, int i2) {
        this.f23851c = pVar;
        this.f23852d = iVar;
        this.b = i2;
    }
}
