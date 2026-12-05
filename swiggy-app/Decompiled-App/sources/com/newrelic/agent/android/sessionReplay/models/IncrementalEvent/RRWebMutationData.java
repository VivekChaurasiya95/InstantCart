package com.newrelic.agent.android.sessionReplay.models.IncrementalEvent;

import com.newrelic.agent.android.sessionReplay.models.Attributes;
import com.newrelic.agent.android.sessionReplay.models.RRWebNode;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class RRWebMutationData extends RRWebIncrementalData {
    public List<AddRecord> adds;
    public List<AttributeRecord> attributes;
    public List<RemoveRecord> removes;
    public List<TextRecord> texts;

    public static class AddRecord implements MutationRecord {
        public Integer nextId;
        public RRWebNode node;
        public int parentId;

        public AddRecord(int i2, Integer num, RRWebNode rRWebNode) {
            this.parentId = i2;
            this.nextId = num;
            this.node = rRWebNode;
        }
    }

    public static class AttributeRecord implements MutationRecord {
        public Attributes attributes;
        public int id;

        public AttributeRecord(int i2, Attributes attributes) {
            this.id = i2;
            this.attributes = attributes;
        }
    }

    public static class RemoveRecord implements MutationRecord {
        public int id;
        public int parentId;

        public RemoveRecord(int i2, int i3) {
            this.parentId = i2;
            this.id = i3;
        }
    }

    public static class TextRecord implements MutationRecord {
        public int id;
        public String value;

        public TextRecord(int i2, String str) {
            this.id = i2;
            this.value = str;
        }
    }

    public RRWebMutationData() {
        this.source = 0;
    }
}
