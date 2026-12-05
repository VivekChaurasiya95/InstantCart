package com.swiggy.android.dw.schema.mutator.property;

import com.swiggy.android.dw.schema.model.v2.m1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class PropertyMutatorMapperImpl$getMutator$1 extends FunctionReferenceImpl implements Function1<m1, m1> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        m1 m1Var = (m1) obj;
        m1Var.getClass();
        return ((a) this.receiver).a(m1Var).v();
    }
}
