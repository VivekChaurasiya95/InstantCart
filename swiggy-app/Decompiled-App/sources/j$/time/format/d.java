package j$.time.format;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e[] f87069a;
    public final boolean b;

    /* JADX WARN: Illegal instructions before constructor call */
    public d(List list, boolean z) {
        ArrayList arrayList = (ArrayList) list;
        this((e[]) arrayList.toArray(new e[arrayList.size()]), z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001f, code lost:
    
        if (r2 != false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0021, code lost:
    
        r7.f87123c--;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0026, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
    
        if (r2 != false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002f, code lost:
    
        return true;
     */
    /* JADX WARN: Undo finally extract visitor
    java.lang.NullPointerException: Cannot invoke "Object.hashCode()" because "this.second" is null
    	at jadx.core.utils.Pair.hashCode(Pair.java:35)
    	at java.base/java.util.HashMap.hash(HashMap.java:338)
    	at java.base/java.util.HashMap.getNode(HashMap.java:568)
    	at java.base/java.util.HashMap.containsKey(HashMap.java:594)
    	at jadx.core.dex.visitors.finaly.traverser.state.TraverserGlobalCommonState.hasBlocksBeenCached(TraverserGlobalCommonState.java:35)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.MergePathActivePathTraverserHandler.handle(MergePathActivePathTraverserHandler.java:174)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.AbstractActivePathTraverserHandler.process(AbstractActivePathTraverserHandler.java:19)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.processHandlerImplementations(TraverserController.java:43)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.advance(TraverserController.java:156)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.process(TraverserController.java:79)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.findCommonInsns(MarkFinallyVisitor.java:404)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.extractFinally(MarkFinallyVisitor.java:284)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.processTryBlock(MarkFinallyVisitor.java:202)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.visit(MarkFinallyVisitor.java:135)
     */
    @Override // j$.time.format.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean p(w wVar, StringBuilder sb) {
        int length = sb.length();
        boolean z = this.b;
        if (z) {
            wVar.f87123c++;
        }
        try {
            for (e eVar : this.f87069a) {
                if (!eVar.p(wVar, sb)) {
                    sb.setLength(length);
                }
            }
        } catch (Throwable th) {
            if (z) {
                wVar.f87123c--;
            }
            throw th;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        e[] eVarArr = this.f87069a;
        if (eVarArr != null) {
            boolean z = this.b;
            sb.append(z ? "[" : "(");
            for (e eVar : eVarArr) {
                sb.append(eVar);
            }
            sb.append(z ? "]" : ")");
        }
        return sb.toString();
    }

    @Override // j$.time.format.e
    public final int y(u uVar, CharSequence charSequence, int i2) {
        boolean z = this.b;
        e[] eVarArr = this.f87069a;
        int i3 = 0;
        if (!z) {
            int length = eVarArr.length;
            while (i3 < length) {
                i2 = eVarArr[i3].y(uVar, charSequence, i2);
                if (i2 < 0) {
                    return i2;
                }
                i3++;
            }
            return i2;
        }
        ArrayList arrayList = uVar.f87117d;
        b0 b0VarC = uVar.c();
        b0VarC.getClass();
        b0 b0Var = new b0();
        ((HashMap) b0Var.f87060a).putAll(b0VarC.f87060a);
        b0Var.b = b0VarC.b;
        b0Var.f87061c = b0VarC.f87061c;
        b0Var.f87062d = b0VarC.f87062d;
        arrayList.add(b0Var);
        int length2 = eVarArr.length;
        int iY = i2;
        while (i3 < length2) {
            iY = eVarArr[i3].y(uVar, charSequence, iY);
            if (iY < 0) {
                ArrayList arrayList2 = uVar.f87117d;
                arrayList2.remove(arrayList2.size() - 1);
                return i2;
            }
            i3++;
        }
        ArrayList arrayList3 = uVar.f87117d;
        arrayList3.remove(arrayList3.size() - 2);
        return iY;
    }

    public d(e[] eVarArr, boolean z) {
        this.f87069a = eVarArr;
        this.b = z;
    }
}
