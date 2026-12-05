package com.bureau.devicefingerprint.datacollectors;

import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import com.bureau.devicefingerprint.tools.NDKMappers;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.k;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NDKMappers f15725a;

    public c(NDKMappers nDKMappers) {
        Deobfuscator$devicefingerprint$Release.getString(-27120274101635L);
        nDKMappers.getClass();
        this.f15725a = nDKMappers;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [kotlin.Result$Failure] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v8 */
    public static List a() {
        ?? failure;
        Object failure2;
        List listJ = a0.j(Deobfuscator$devicefingerprint$Release.getString(-28696527099267L), Deobfuscator$devicefingerprint$Release.getString(-28851145921923L), Deobfuscator$devicefingerprint$Release.getString(-28979994940803L), Deobfuscator$devicefingerprint$Release.getString(-29091664090499L), Deobfuscator$devicefingerprint$Release.getString(-29297822520707L), Deobfuscator$devicefingerprint$Release.getString(-29495391016323L), Deobfuscator$devicefingerprint$Release.getString(-29731614217603L), Deobfuscator$devicefingerprint$Release.getString(-29924887745923L), Deobfuscator$devicefingerprint$Release.getString(-30105276372355L), Deobfuscator$devicefingerprint$Release.getString(-30277075064195L), Deobfuscator$devicefingerprint$Release.getString(-30470348592515L), Deobfuscator$devicefingerprint$Release.getString(-30573427807619L), Deobfuscator$devicefingerprint$Release.getString(-30710866761091L));
        try {
            k kVar = Result.b;
            failure = new ArrayList();
            for (Object obj : listJ) {
                String str = (String) obj;
                try {
                    k kVar2 = Result.b;
                    Class.forName(str);
                    failure2 = Boolean.TRUE;
                } catch (Throwable th) {
                    k kVar3 = Result.b;
                    failure2 = new Result.Failure(th);
                }
                Object obj2 = Boolean.FALSE;
                if (failure2 instanceof Result.Failure) {
                    failure2 = obj2;
                }
                if (((Boolean) failure2).booleanValue()) {
                    failure.add(obj);
                }
            }
        } catch (Throwable th2) {
            k kVar4 = Result.b;
            failure = new Result.Failure(th2);
        }
        EmptyList emptyList = EmptyList.f87280a;
        k kVar5 = Result.b;
        boolean z = failure instanceof Result.Failure;
        ?? r1 = failure;
        if (z) {
            r1 = emptyList;
        }
        return (List) r1;
    }

    public static List b() {
        EmptyList emptyList = EmptyList.f87280a;
        try {
            List listJ = a0.j(Deobfuscator$devicefingerprint$Release.getString(-27167518741891L), Deobfuscator$devicefingerprint$Release.getString(-27197583512963L), Deobfuscator$devicefingerprint$Release.getString(-27240533185923L), Deobfuscator$devicefingerprint$Release.getString(-27283482858883L), Deobfuscator$devicefingerprint$Release.getString(-27317842597251L), Deobfuscator$devicefingerprint$Release.getString(-27356497302915L), Deobfuscator$devicefingerprint$Release.getString(-27382267106691L), Deobfuscator$devicefingerprint$Release.getString(-27438101681539L), Deobfuscator$devicefingerprint$Release.getString(-27493936256387L), Deobfuscator$devicefingerprint$Release.getString(-27545475863939L), Deobfuscator$devicefingerprint$Release.getString(-27601310438787L), Deobfuscator$devicefingerprint$Release.getString(-27627080242563L), Deobfuscator$devicefingerprint$Release.getString(-27670029915523L), Deobfuscator$devicefingerprint$Release.getString(-27704389653891L), Deobfuscator$devicefingerprint$Release.getString(-27725864490371L), Deobfuscator$devicefingerprint$Release.getString(-27755929261443L), Deobfuscator$devicefingerprint$Release.getString(-27777404097923L), Deobfuscator$devicefingerprint$Release.getString(-27807468868995L), Deobfuscator$devicefingerprint$Release.getString(-27841828607363L), Deobfuscator$devicefingerprint$Release.getString(-27876188345731L), Deobfuscator$devicefingerprint$Release.getString(-27897663182211L), Deobfuscator$devicefingerprint$Release.getString(-27936317887875L), Deobfuscator$devicefingerprint$Release.getString(-27966382658947L));
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            Deobfuscator$devicefingerprint$Release.getString(-28005037364611L);
            stackTrace.getClass();
            ArrayList arrayList = new ArrayList(stackTrace.length);
            for (StackTraceElement stackTraceElement : stackTrace) {
                String className = stackTraceElement.getClassName();
                Deobfuscator$devicefingerprint$Release.getString(-28103821612419L);
                className.getClass();
                String lowerCase = className.toLowerCase(Locale.ROOT);
                Deobfuscator$devicefingerprint$Release.getString(-28159656187267L);
                lowerCase.getClass();
                arrayList.add(lowerCase);
            }
            StackTraceElement[] stackTrace2 = new Throwable().getStackTrace();
            Deobfuscator$devicefingerprint$Release.getString(-28378699519363L);
            stackTrace2.getClass();
            ArrayList arrayList2 = new ArrayList(stackTrace2.length);
            for (StackTraceElement stackTraceElement2 : stackTrace2) {
                String lowerCase2 = (stackTraceElement2.getClassName() + ":" + stackTraceElement2.getMethodName()).toLowerCase(Locale.ROOT);
                Deobfuscator$devicefingerprint$Release.getString(-28477483767171L);
                lowerCase2.getClass();
                arrayList2.add(lowerCase2);
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : listJ) {
                String str = (String) obj;
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (StringsKt.K((String) it.next(), str, false)) {
                            }
                        }
                        arrayList3.add(obj);
                        break;
                    }
                }
                if (!arrayList2.isEmpty()) {
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        if (StringsKt.K((String) it2.next(), str, false)) {
                            arrayList3.add(obj);
                            break;
                        }
                    }
                }
            }
            return arrayList3;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return emptyList;
        }
    }
}
