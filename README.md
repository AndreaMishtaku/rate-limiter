# Rate Limiter Middleware 

## Overview

A middleware component that limits how many requests a client can make within a time window.

## Core 

* Identify clients by **IP address** extracted from incoming HTTP requests.
* Enforce a configurable limit of **N requests per minute** per IP.

## Behavior
* For each request, the middleware checks the current request count stored for that client’s IP.
* If the client is within the limit, the request continues through the filter chain.
* If the limit is exceeded, the middleware stops further processing.



