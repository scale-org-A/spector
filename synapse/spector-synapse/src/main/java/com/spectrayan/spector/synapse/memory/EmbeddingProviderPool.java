/*
 * Copyright 2026 Spectrayan
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.spectrayan.spector.synapse.memory;

import com.spectrayan.spector.provider.embedding.EmbeddingProvider;

/**
 * Reference-counted pool of embedding providers, keyed by configuration fingerprint.
 *
 * <p>All mechanics live in {@link ReferenceCountedProviderPool}; this subclass exists only to fix the type
 * and the log wording. See that class for why the key is a fingerprint rather than a namespace id, and why
 * the pool refuses at its cap instead of evicting.</p>
 */
public final class EmbeddingProviderPool extends ReferenceCountedProviderPool<EmbeddingProvider> {

    /**
     * Creates a pool with the default configuration cap.
     */
    public EmbeddingProviderPool() {
        this(DEFAULT_MAX_CONFIGURATIONS);
    }

    /**
     * Creates a pool with an explicit cap on distinct live configurations.
     *
     * @param maxConfigurations the cap; values below 1 are raised to 1
     */
    public EmbeddingProviderPool(int maxConfigurations) {
        super("embedding provider", maxConfigurations);
    }
}
