package com.fingerprintjs.android.fingerprint.tools.parsers;

import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0018\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00040\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "", "it", "", "Lkotlin/Pair;", "", "invoke", "(Ljava/util/List;)Ljava/lang/Integer;"}, k = 3, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class CpuInfoParserKt$parseCpuInfo$repeatedBlankLinesIndices$2 extends Lambda implements Function1<List<? extends Pair<? extends String, ? extends Integer>>, Integer> {
    public static final CpuInfoParserKt$parseCpuInfo$repeatedBlankLinesIndices$2 b = new CpuInfoParserKt$parseCpuInfo$repeatedBlankLinesIndices$2(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List list = (List) obj;
        list.getClass();
        String str = (String) ((Pair) list.get(0)).f87263a;
        Pair pair = (Pair) list.get(1);
        String str2 = (String) pair.f87263a;
        int iIntValue = ((Number) pair.b).intValue();
        if (StringsKt.T(str) && StringsKt.T(str2)) {
            return Integer.valueOf(iIntValue);
        }
        return null;
    }
}
