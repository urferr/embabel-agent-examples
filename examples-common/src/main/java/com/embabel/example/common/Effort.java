package com.embabel.example.common;

import com.embabel.common.ai.model.Thinking;

public interface Effort {
	static final Thinking LOW = Thinking.withTokenBudget(512);

	static final Thinking MEDIUM = Thinking.withTokenBudget(1024);
}
