# AI Native Development

The system uses an AI Native Development approach which centralises the 'spec' as the primary artifact for code generation and make the code and test files into derived artifacts that should be able to be regenerated from the spec at any time.  

The spec includes information about the _intent_ of the software, and may contain or link to files containing the API and test cases.   Over time, the spec may be updated to add new features or requirements, and fresh code and test implementation will be generated to match the spec.  

We often (but not always) call spec-centric modules a "tile". A project can contain many tiles.
