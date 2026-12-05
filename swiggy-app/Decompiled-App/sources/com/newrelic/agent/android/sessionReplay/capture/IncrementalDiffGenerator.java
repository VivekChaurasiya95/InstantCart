package com.newrelic.agent.android.sessionReplay.capture;

import com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class IncrementalDiffGenerator {

    public interface Diffable {
        int getId();

        boolean hasChanged(Diffable diffable);
    }

    public static class Entry {
        Integer index;
        boolean isSymbol;
        Symbol symbol;

        public static Entry index(int i2) {
            Entry entry = new Entry();
            entry.index = Integer.valueOf(i2);
            entry.isSymbol = false;
            return entry;
        }

        public static Entry symbol(Symbol symbol) {
            Entry entry = new Entry();
            entry.symbol = symbol;
            entry.isSymbol = true;
            return entry;
        }
    }

    public static class Operation {
        private AddChange addChange;
        private RemoveChange removeChange;
        private Type type;
        private UpdateChange updateChange;

        public static class AddChange {
            private Integer id;
            private SessionReplayViewThingyInterface node;
            private int parentId;

            public AddChange(int i2, Integer num, SessionReplayViewThingyInterface sessionReplayViewThingyInterface) {
                this.parentId = i2;
                this.id = num;
                this.node = sessionReplayViewThingyInterface;
            }

            public Integer getId() {
                return this.id;
            }

            public SessionReplayViewThingyInterface getNode() {
                return this.node;
            }

            public int getParentId() {
                return this.parentId;
            }
        }

        public static class RemoveChange {
            private int id;
            private int parentId;

            public RemoveChange(int i2, int i3) {
                this.parentId = i2;
                this.id = i3;
            }

            public int getId() {
                return this.id;
            }

            public int getParentId() {
                return this.parentId;
            }
        }

        public enum Type {
            ADD,
            REMOVE,
            UPDATE
        }

        public static class UpdateChange {
            private SessionReplayViewThingyInterface newElement;
            private SessionReplayViewThingyInterface oldElement;

            public UpdateChange(SessionReplayViewThingyInterface sessionReplayViewThingyInterface, SessionReplayViewThingyInterface sessionReplayViewThingyInterface2) {
                this.oldElement = sessionReplayViewThingyInterface;
                this.newElement = sessionReplayViewThingyInterface2;
            }

            public SessionReplayViewThingyInterface getNewElement() {
                return this.newElement;
            }

            public SessionReplayViewThingyInterface getOldElement() {
                return this.oldElement;
            }
        }

        private Operation(Type type) {
            this.type = type;
        }

        public static Operation add(AddChange addChange) {
            Operation operation = new Operation(Type.ADD);
            operation.addChange = addChange;
            return operation;
        }

        public static Operation remove(RemoveChange removeChange) {
            Operation operation = new Operation(Type.REMOVE);
            operation.removeChange = removeChange;
            return operation;
        }

        public static Operation update(UpdateChange updateChange) {
            Operation operation = new Operation(Type.UPDATE);
            operation.updateChange = updateChange;
            return operation;
        }

        public AddChange getAddChange() {
            return this.addChange;
        }

        public RemoveChange getRemoveChange() {
            return this.removeChange;
        }

        public Type getType() {
            return this.type;
        }

        public UpdateChange getUpdateChange() {
            return this.updateChange;
        }
    }

    public static List<Operation> generateDiff(List<SessionReplayViewThingyInterface> list, List<SessionReplayViewThingyInterface> list2) {
        int iIntValue;
        int iIntValue2;
        Integer num;
        Symbol symbol;
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (SessionReplayViewThingyInterface sessionReplayViewThingyInterface : list2) {
            Symbol symbol2 = (Symbol) map.get(Integer.valueOf(sessionReplayViewThingyInterface.getViewId()));
            if (symbol2 == null) {
                symbol2 = new Symbol(true);
                map.put(Integer.valueOf(sessionReplayViewThingyInterface.getViewId()), symbol2);
            }
            symbol2.occurrencesInNew++;
            arrayList.add(Entry.symbol(symbol2));
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            SessionReplayViewThingyInterface sessionReplayViewThingyInterface2 = list.get(i2);
            if (map.containsKey(Integer.valueOf(sessionReplayViewThingyInterface2.getViewId()))) {
                symbol = (Symbol) map.get(Integer.valueOf(sessionReplayViewThingyInterface2.getViewId()));
                if (symbol.occurrencesInOld == 0) {
                    symbol.indexInOld = Integer.valueOf(i2);
                }
            } else {
                symbol = new Symbol(false, Integer.valueOf(i2));
                map.put(Integer.valueOf(sessionReplayViewThingyInterface2.getViewId()), symbol);
            }
            symbol.occurrencesInOld++;
            arrayList2.add(Entry.symbol(symbol));
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            Entry entry = (Entry) arrayList.get(i3);
            if (entry.isSymbol) {
                Symbol symbol3 = entry.symbol;
                if (symbol3.inNew && (num = symbol3.indexInOld) != null && symbol3.occurrencesInOld == 1 && symbol3.occurrencesInNew == 1) {
                    arrayList.set(i3, Entry.index(num.intValue()));
                    arrayList2.set(entry.symbol.indexInOld.intValue(), Entry.index(i3));
                }
            }
        }
        if (arrayList.size() > 1) {
            for (int i4 = 0; i4 < arrayList.size() - 1; i4++) {
                Entry entry2 = (Entry) arrayList.get(i4);
                if (!entry2.isSymbol && (iIntValue2 = entry2.index.intValue() + 1) < arrayList2.size()) {
                    int i5 = i4 + 1;
                    Entry entry3 = (Entry) arrayList.get(i5);
                    Entry entry4 = (Entry) arrayList2.get(iIntValue2);
                    if (entry3.isSymbol && entry4.isSymbol && entry3.symbol == entry4.symbol) {
                        arrayList.set(i5, Entry.index(iIntValue2));
                        arrayList2.set(iIntValue2, Entry.index(i5));
                    }
                }
            }
        }
        if (arrayList.size() > 1) {
            for (int size = arrayList.size() - 1; size > 0; size--) {
                Entry entry5 = (Entry) arrayList.get(size);
                if (!entry5.isSymbol && (iIntValue = entry5.index.intValue() - 1) >= 0) {
                    int i6 = size - 1;
                    Entry entry6 = (Entry) arrayList.get(i6);
                    Entry entry7 = (Entry) arrayList2.get(iIntValue);
                    if (entry6.isSymbol && entry7.isSymbol && entry6.symbol == entry7.symbol) {
                        arrayList.set(i6, Entry.index(iIntValue));
                        arrayList2.set(iIntValue, Entry.index(i6));
                    }
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int[] iArr = new int[arrayList2.size()];
        int i7 = 0;
        for (int i8 = 0; i8 < arrayList2.size(); i8++) {
            iArr[i8] = i7;
            if (((Entry) arrayList2.get(i8)).isSymbol) {
                arrayList3.add(Operation.remove(new Operation.RemoveChange(list.get(i8).getParentViewId(), list.get(i8).getViewId())));
                i7++;
            }
        }
        int i9 = 0;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            Entry entry8 = (Entry) arrayList.get(i10);
            if (entry8.isSymbol) {
                arrayList3.add(Operation.add(new Operation.AddChange(list2.get(i10).getParentViewId(), Integer.valueOf(list2.get(i10).getViewId()), list2.get(i10))));
                i9++;
            } else {
                int iIntValue3 = entry8.index.intValue();
                int i11 = iArr[iIntValue3];
                SessionReplayViewThingyInterface sessionReplayViewThingyInterface3 = list2.get(i10);
                SessionReplayViewThingyInterface sessionReplayViewThingyInterface4 = list.get(iIntValue3);
                if ((iIntValue3 - i11) + i9 != i10) {
                    arrayList3.add(Operation.remove(new Operation.RemoveChange(sessionReplayViewThingyInterface3.getParentViewId(), sessionReplayViewThingyInterface3.getViewId())));
                    arrayList3.add(Operation.add(new Operation.AddChange(sessionReplayViewThingyInterface3.getParentViewId(), Integer.valueOf(sessionReplayViewThingyInterface3.getViewId()), sessionReplayViewThingyInterface3)));
                } else if (sessionReplayViewThingyInterface3.getClass() == sessionReplayViewThingyInterface4.getClass() && sessionReplayViewThingyInterface3.hasChanged(sessionReplayViewThingyInterface4)) {
                    arrayList3.add(Operation.update(new Operation.UpdateChange(sessionReplayViewThingyInterface4, sessionReplayViewThingyInterface3)));
                }
            }
        }
        return arrayList3;
    }

    public static class Symbol {
        boolean inNew;
        Integer indexInOld;
        int occurrencesInNew;
        int occurrencesInOld;

        public Symbol(boolean z, Integer num) {
            this.occurrencesInOld = 0;
            this.occurrencesInNew = 0;
            this.inNew = z;
            this.indexInOld = num;
        }

        public Symbol(boolean z) {
            this(z, null);
        }
    }
}
